package com.example.october7th;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;

import java.util.Random;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {

    Switch swVerity;
    TextView tvUserName;
    Button btnSendMessage;
    Button btnFollow;
    EditText PlaceToGuess;
    Button btnCheck, btnNewGame;
    TextView textMessage, textCounter;

    int randomNumber;
    int counter = 0;
    boolean gameFinished = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        PlaceToGuess = findViewById(R.id.PlaceToGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        textCounter = findViewById(R.id.textCounter);
        textMessage = findViewById(R.id.textMessage);
        btnSendMessage.setOnClickListener(this);
        btnFollow.setOnClickListener(this);
    }
    public void newGame() {
        randomNumber = new Random().nextInt(100) + 1;

        counter = 0;
        gameFinished = false;

        PlaceToGuess.setText("");
        textMessage.setText("משחק חדש! נסה לנחש את המספר");
        textCounter.setText("מספר ניסיונות: 0");

        btnCheck.setEnabled(true);
    }

    @Override
    public void onClick(View v) {
        if(v==btnNewGame){
            newGame();
        }
        if(v==btnCheck){
            int guess = 0;

            if (guess > randomNumber) {
                textMessage.setText("המספר גדול מדי, נסה מספר קטן יותר");
            }
            else if (guess < randomNumber) {
                textMessage.setText("המספר קטן מדי, נסה מספר גדול יותר");
            }
            else {
                textMessage.setText("כל הכבוד! גילית את המספר הנכון ב"+ counter + "ניסיונות");
            }
            counter++;
            textCounter.setText("מספר ניסיונות: " + counter);
        }

    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {

    }
//d
}
package com.example.october7th;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.EditText;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "Rinat";
    EditText etPlaceToGuess;
    Button btnCheck, btnNewGame;
    TextView tvMessage, tvCounter;

    int randomNumber;
    int counter;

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

        initViews();
        setListeners();

        newGame();
    }

    private void setListeners() {
        btnCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkGuess();
            }
        });
        btnNewGame.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                newGame();
            }
        });
    }

    private void checkGuess() {
        counter++;

        int guess = Integer.parseInt(etPlaceToGuess.getText().toString());

        Log.d(TAG,"ניסיון משפר"+ counter + "המספר שניחשנו " + guess);

        if (guess > randomNumber) {
            tvMessage.setText("המספר גדול מדי, נסה מספר קטן יותר");
        }
        else if (guess < randomNumber) {
            tvMessage.setText("המספר קטן מדי, נסה מספר גדול יותר");
        }
        else {
            tvMessage.setText("כל הכבוד! גילית את המספר הנכון ב"+ counter + "ניסיונות");
        }
        tvCounter.setText("מספר ניסיונות: " + counter);
    }

    private void initViews() {
        etPlaceToGuess = findViewById(R.id.PlaceToGuess);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);
        tvCounter = findViewById(R.id.textCounter);
        tvMessage = findViewById(R.id.textMessage);
    }

    public void newGame() {
        randomNumber = new Random().nextInt(100) + 1;
        Log.d(TAG,randomNumber+"");

        counter = 0;

        etPlaceToGuess.setText("");
        tvMessage.setText("משחק חדש! נסה לנחש את המספר");
        tvCounter.setText("מספר ניסיונות: 0");

        btnCheck.setEnabled(true);
    }
}
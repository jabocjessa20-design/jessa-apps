package com.example.wordsearchappjessa2;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity {

    private TextView wordListText;
    private GridLayout gridLayout;
    private Button resetButton, nextButton;

    // Levels data
    private ArrayList<String[]> levelsWords = new ArrayList<>();
    private ArrayList<String[][]> levelsGrids = new ArrayList<>();
    private int currentLevel = 0;

    private String[] currentWords;
    private String[][] currentGrid;
    private HashMap<String, Boolean> foundWords = new HashMap<>();
    private ArrayList<TextView> selectedLetters = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        wordListText = findViewById(R.id.wordListText);
        gridLayout = findViewById(R.id.gridLayout);
        resetButton = findViewById(R.id.resetButton);
        nextButton = findViewById(R.id.nextButton);

        // --- LEVELS DATA ---

        // Level 1
        levelsWords.add(new String[]{"ANDROID", "KOTLIN", "JAVA"});
        levelsGrids.add(new String[][]{
                {"A","N","D","R","O","I","D","X","Y","Z"},
                {"K","O","T","L","I","N","A","B","C","D"},
                {"J","A","V","A","F","G","H","I","J","K"},
                {"L","A","B","C","D","E","F","G","H"},
                {"M","N","O","P","Q","R","S","T","U"},
                {"W","X","Y","Z","A","B","C","D","E"},
                {"G","H","I","J","K","L","M","N","O"},
                {"Q","R","S","T","U","V","W","X","Y"},
                {"A","B","C","D","E","F","G","H","I"},
                {"K","L","M","N","O","P","Q","R","S"}
        });

        // Level 2
        levelsWords.add(new String[]{"MOBILE","STUDIO","BUTTON"});
        levelsGrids.add(new String[][]{
                {"M","O","B","I","L","E","A","B","C","D"},
                {"S","T","U","D","I","O","X","Y","Z","J"},
                {"B","U","T","T","O","N","F","G","H","I"},
                {"A","B","C","D","E","F","G","H","I","J"},
                {"K","L","M","N","O","P","Q","R","S","T"},
                {"U","V","W","X","Y","Z","A","B","C","D"},
                {"E","F","G","H","I","J","K","L","M","N"},
                {"O","P","Q","R","S","T","U","V","W","X"},
                {"Y","Z","A","B","C","D","E","F","G","H"},
                {"I","J","K","L","M","N","O","P","Q","R"}
        });

        // Level 3
        levelsWords.add(new String[]{"JAVA","XML","LAYOUT"});
        levelsGrids.add(new String[][]{
                {"J","A","V","A","X","Y","Z","A","B","C"},
                {"X","M","L","D","E","F","G","H","I","J"},
                {"L","A","Y","O","U","T","K","L","M","N"},
                {"A","B","C","D","E","F","G","H","I","J"},
                {"K","L","M","N","O","P","Q","R","S","T"},
                {"U","V","W","X","Y","Z","A","B","C","D"},
                {"E","F","G","H","I","J","K","L","M","N"},
                {"O","P","Q","R","S","T","U","V","W","X"},
                {"Y","Z","A","B","C","D","E","F","G","H"},
                {"I","J","K","L","M","N","O","P","Q","R"}
        });

        // Level 4
        levelsWords.add(new String[]{"BUTTON","RESET","NEXT"});
        levelsGrids.add(new String[][]{
                {"B","U","T","T","O","N","X","Y","Z","A"},
                {"R","E","S","E","T","B","C","D","E","F"},
                {"N","E","X","T","G","H","I","J","K","L"},
                {"A","B","C","D","E","F","G","H","I","J"},
                {"K","L","M","N","O","P","Q","R","S","T"},
                {"U","V","W","X","Y","Z","A","B","C","D"},
                {"E","F","G","H","I","J","K","L","M","N"},
                {"O","P","Q","R","S","T","U","V","W","X"},
                {"Y","Z","A","B","C","D","E","F","G","H"},
                {"I","J","K","L","M","N","O","P","Q","R"}
        });

        // Level 5
        levelsWords.add(new String[]{"DEBUG","CODE","ANDROID"});
        levelsGrids.add(new String[][]{
                {"D","E","B","U","G","X","Y","Z","A","B"},
                {"C","O","D","E","A","B","C","D","E","F"},
                {"A","N","D","R","O","I","D","G","H","I"},
                {"J","K","L","M","N","O","P","Q","R","S"},
                {"T","U","V","W","X","Y","Z","A","B","C"},
                {"D","E","F","G","H","I","J","K","L","M"},
                {"N","O","P","Q","R","S","T","U","V","W"},
                {"X","Y","Z","A","B","C","D","E","F","G"},
                {"H","I","J","K","L","M","N","O","P","Q"},
                {"R","S","T","U","V","W","X","Y","Z","A"}
        });

        // Load first level
        loadLevel(currentLevel);

        // Reset button
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetLevel();
            }
        });

        // Next Level button
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                currentLevel++;
                if(currentLevel >= levelsWords.size()){
                    Toast.makeText(MainActivity.this,"You finished all levels!",Toast.LENGTH_LONG).show();
                    nextButton.setVisibility(View.GONE);
                } else {
                    loadLevel(currentLevel);
                    nextButton.setVisibility(View.GONE);
                }
            }
        });
    }

    private void loadLevel(int level){
        gridLayout.removeAllViews();
        selectedLetters.clear();
        currentWords = levelsWords.get(level);
        currentGrid = levelsGrids.get(level);

        foundWords.clear();
        for(String word: currentWords){
            foundWords.put(word,false);
        }

        updateWordListDisplay();
        fillGrid();
    }

    private void fillGrid(){
        for(int row=0; row<currentGrid.length; row++){
            for(int col=0; col<currentGrid[row].length; col++){
                final TextView tv = new TextView(this);
                tv.setText(currentGrid[row][col]);
                tv.setTextSize(18f);
                tv.setPadding(16,16,16,16);
                tv.setBackgroundColor(Color.LTGRAY);

                tv.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        selectLetter(tv);
                    }
                });

                gridLayout.addView(tv);
            }
        }
    }

    private void selectLetter(TextView tv){
        if(selectedLetters.contains(tv)){
            tv.setBackgroundColor(Color.LTGRAY);
            selectedLetters.remove(tv);
            return;
        }

        selectedLetters.add(tv);
        tv.setBackgroundColor(Color.YELLOW);

        StringBuilder sb = new StringBuilder();
        for(TextView t:selectedLetters){
            sb.append(t.getText().toString());
        }
        String currentWord = sb.toString();

        if(foundWords.containsKey(currentWord) && !foundWords.get(currentWord)){
            for(TextView t:selectedLetters){
                t.setBackgroundColor(Color.GREEN);
            }
            selectedLetters.clear();

            foundWords.put(currentWord,true);
            updateWordListDisplay();

            Toast.makeText(this,"You found "+currentWord+"!",Toast.LENGTH_SHORT).show();

            if(allWordsFound()){
                Toast.makeText(this,"Level Complete!",Toast.LENGTH_SHORT).show();
                nextButton.setVisibility(View.VISIBLE);
            }
        }
    }

    private boolean allWordsFound(){
        for(Boolean found : foundWords.values()){
            if(!found) return false;
        }
        return true;
    }

    private void resetLevel(){
        selectedLetters.clear();
        for(int i=0; i<gridLayout.getChildCount(); i++){
            TextView tv = (TextView) gridLayout.getChildAt(i);
            tv.setBackgroundColor(Color.LTGRAY);
        }

        for(String word: foundWords.keySet()){
            foundWords.put(word,false);
        }
        updateWordListDisplay();
        nextButton.setVisibility(View.GONE);
    }

    private void updateWordListDisplay(){
        StringBuilder builder = new StringBuilder("Words to find:\n");
        for(String word: foundWords.keySet()){
            if(foundWords.get(word)){
                builder.append("✅ ").append(word).append("\n");
            } else {
                builder.append("• ").append(word).append("\n");
            }
        }
        wordListText.setText(builder.toString());
    }
}
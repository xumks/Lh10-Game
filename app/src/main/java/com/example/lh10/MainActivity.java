package com.example.lh10;

import androidx.appcompat.app.AppCompatActivity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;

public class MainActivity extends AppCompatActivity {
    private Button startGameButton;
    private CheckBox backgroundMusicCheckbox;
    private RadioGroup difficultyRadioGroup;
    private Button exitGameButton;
    private MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        startGameButton = findViewById(R.id.start_game_button);
        backgroundMusicCheckbox = findViewById(R.id.background_music_checkbox);
        difficultyRadioGroup = findViewById(R.id.difficulty_radio_group);
        exitGameButton = findViewById(R.id.exit_game_button);

        // 开始游戏按钮点击事件
        startGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // 在这里添加开始游戏的逻辑
                // 例如启动游戏界面
            }
        });

        // 背景音乐复选框点击事件
        backgroundMusicCheckbox.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isChecked = backgroundMusicCheckbox.isChecked();
                if (isChecked) {
                    playBackgroundMusic();
                } else {
                    pauseBackgroundMusic();
                }
            }
        });

        // 游戏难度单选组选择事件
        difficultyRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                RadioButton selectedRadioButton = findViewById(checkedId);
                if (selectedRadioButton!= null) {
                    String difficulty = selectedRadioButton.getText().toString();
                    // 根据难度级别（difficulty）来设置游戏难度
                }
            }
        });

        // 退出游戏按钮点击事件
        exitGameButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void playBackgroundMusic() {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(this, R.raw.five);
            mediaPlayer.setLooping(true);
        }
        if (!mediaPlayer.isPlaying()) {
            mediaPlayer.start();
        }
    }

    private void pauseBackgroundMusic() {
        if (mediaPlayer!= null && mediaPlayer.isPlaying()) {
            mediaPlayer.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (mediaPlayer!= null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }
}
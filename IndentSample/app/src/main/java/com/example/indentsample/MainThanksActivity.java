package com.example.indentsample;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainThanksActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_thanks);
        //前の画面から渡されたIndentを取得する
        Intent intent = getIntent();
        //Intentに接続されている「menuName」というキーの文字列を取得する
        String menuName = intent.getStringExtra("menuName");
        //Intent～           「menuPrice」～
        String menuPrice = intent.getStringExtra("menuPrice");
        //activity_menu_thanks.xmlの中のIDがtv_MenuNameのものを紐づける
        TextView tvMenuName = findViewById(R.id.tvMenuName);
        //activity_menu_thanks.xmlの中のIDがtvMenuPriceのものを紐づける
        TextView tvMenuPrice = findViewById(R.id.tvMenuPrice);
        //tvMenuNameに対して、テキストを設定する（さっき取得したもの）
        tvMenuName.setText(menuName);
        //tvMenuPriceに対して、テキストを設定する（さっき取得したもの）
        tvMenuPrice.setText(menuPrice);

    }
}
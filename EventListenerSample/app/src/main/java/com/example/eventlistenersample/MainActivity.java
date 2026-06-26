package com.example.eventlistenersample;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

//AppCompatActivityクラス：Androidで画面を作るための機能が用意されたクラス。継承で機能を使えるようにする
public class MainActivity extends AppCompatActivity {
    @Override
    //onCreateメソッドはAndroidの画面が作られるときに一度だけ呼ばれる（再生成時も）
    //Bundleクラス：データをKeyとValueで管理するクラス（Mapのようなもの、Android要に最適化されている。）
    //savedInstanceStateには、画面が生成される前に保存された情報が入る。
    protected void onCreate(Bundle savedInstanceState) {
        //親クラス（AppCompatActivity）の初期化処理を実行
        super.onCreate(savedInstanceState);
        //EdgeToEdgeクラス：画面の端から端までコンテンツを表示するためのクラス
        EdgeToEdge.enable(this);
        //activity_main.xmlとの紐づけ（もとはActivityクラスに存在）
        //Rはresフォルダの内容を元に自動的に生成されるクラスのこと、resの情報が入っている。
        //actibity_main.xmlと紐づけている
        setContentView(R.layout.activity_main);
        //Buttonクラス：ボタンに関するクラス
        /*Rの中に、id一覧も保存されているので、findViewByIdメソッドによって
        actibity_main.xmlの中で定義されたID一覧の中からactibity_mainと紐づけている*/
        Button btClick = findViewById(R.id.btClick);
        //下で定義したHelloListenerクラスのインスタンス生成
        HelloListener listener = new HelloListener();
        //ボタンにリスナーを登録することでクリックした時に処理を移譲できる。
        btClick.setOnClickListener(listener);

        //異なるスマホでもレイアウトが崩れないように自動調整してくれる処理
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    //private classなので、HelloListenerはインナークラスとなる
    //InterfaceであるOnClickListenerの実装も同時に行っている
    //ボタンがクリックされたときに呼び出される
    private class HelloListener implements View.OnClickListener{
        @Override
        public void onClick(View v) {
            //EditTextクラス：テキストボックスに関するクラス
            //etNameと紐づけている
            EditText input = findViewById(R.id.etName);
            //TextViewクラス：テキスト表示させることに関するクラス
            //tvOutputと紐づけている。
            TextView output = findViewById(R.id.tvOutput);
            /*input.getText()で入力内容を取得している
            ただし、データ形式がEditableというテキストボックス用のデータになっているので
            toStringメソッドを使ってString型にしている*/
            String inputStr = input.getText().toString();
            //TextViewのoutputに対して文字を設定する
            //設定した内容が表示される
            output.setText(inputStr + "さん、こんにちは");
        }
    }
}
package com.example.indentsample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private Map<String, String> createMenu(String name, String price){
        //HashMapのインスタンスを生成
        Map<String,String> map = new HashMap<>();
        //メニュー名を"name"というキーで登録
        map.put("name",name);
        //メニュー価格を"price"というキーで登録
        map.put("price",price);
        //完成したHashMapのインスタンスを呼び出し元へ帰す
        return map;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        //activity_main.smlにあるListView(ID:lvMenu)との紐づけ
        ListView lvMenu = findViewById(R.id.lvMenu);
        //ArrayListの宣言
        //ArrayListの中身は、HashMap
        List<Map<String, String>> menuList = new ArrayList<>();
        //ArrayListにHashMapを追加していく
        //いちいちHashMapのインスタンス生成、menuListにしていくのは面倒なので、createMenuメソッドを作った
        menuList.add(createMenu("唐揚げ弁当", "800円"));
        menuList.add(createMenu("ハンバーグ定食", "850円"));
        menuList.add(createMenu("生姜焼き定食", "850円"));
        menuList.add(createMenu("ステーキ定食", "1000円"));
        menuList.add(createMenu("野菜炒め定食", "750円"));
        menuList.add(createMenu("とんかつ定食", "900円"));
        menuList.add(createMenu("メンチカツ定食", "850円"));
        menuList.add(createMenu("チキンカツ定食", "900円"));
        menuList.add(createMenu("コロッケ定食", "850円"));
        menuList.add(createMenu("回鍋肉定食", "750円"));
        menuList.add(createMenu("麻婆豆腐定食", "800円"));
        menuList.add(createMenu("青椒肉絲定食", "900円"));
        menuList.add(createMenu("八宝菜定食", "850円"));

        //HashMapのどのキーの値を表示するかを指定
        String[] from = {"name", "price"};
        //simple_list_item_2レイアウト内のどのTextViewに表示するかを指定
        int[] to = {android.R.id.text1, android.R.id.text2};
        //ListViewに表示するためのSimpleAdapterを生成
        //[name]はtext1に、[price]はtext2に表示される
        SimpleAdapter adapter = new SimpleAdapter(MainActivity.this, menuList, android.R.layout.simple_list_item_2, from, to);
        //画面にListView（メニュー一覧）を表示
        lvMenu.setAdapter(adapter);
        //画面にListViewの項目がクリックされたときに実行する処理を設定（下にあるListItemClickListenerクラスのonItemClickメソッドが実行される。）
        lvMenu.setOnItemClickListener(new ListItemClickListener());
    }
    // ListViewの項目がクリックされたときの処理を行うクラス
    private class ListItemClickListener implements AdapterView.OnItemClickListener {
        // ListViewの項目がクリックされると自動的にonItemClickが呼ばれる
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            // クリックされた行のHashMapを取得
            // 取得した内容をHashMapにキャストする
            Map<String, String> item = (HashMap<String, String>) parent.getItemAtPosition(position);

            // 取得したHashMapからメニュー名取得
            String menuName = item.get("name");

            // 取得したHashMapから価格名取得
            String menuPrice = item.get("price");

            // Intentクラス：各部品間でデータのやり取りをしたいときに使うクラス、今回は画面遷移時にクリックした項目のメニュー名と値段を持って行く
            // new Intent(パッケージ名、画面遷移先のクラス名)、これによって画面遷移先のクラスを一意に指定できる
            // 通常、MainActivity.thisでは、MainActivityのインスタンスが帰ってくるが
            // MainActivityはContextクラスを継承しているため、パッケージ名を取ってくることができる、
            Intent intent = new Intent(MainActivity.this, MainThanksActivity.class);

            // putExtraメソッドを使うことで(追加したいデータ、Key Value形式)渡したいデータをまとめることができる
            // メニュー名をIntent変数に格納して遷移先へ持って行けるようにする
            intent.putExtra("menuName", menuName);

            // 価格をIntent変数に格納して遷移先へ持って行けるようにする
            intent.putExtra("menuPrice", menuPrice);

            // MenuThanksActivityへ画面遷移をする
            startActivity(intent);
        }
    }
}
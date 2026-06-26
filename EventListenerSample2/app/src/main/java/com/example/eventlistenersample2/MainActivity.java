package com.example.eventlistenersample2;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    //onCreateメソッドは、Androidの画面が作られるときに一度だけ呼び出される
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        //activitiy_main.xmlと紐づけて、この画面のレイアウトとして設定
        setContentView(R.layout.activity_main);
        //ListViewクラス：ListViewを使うためのクラス、lvMenuと紐づけ
        ListView lvMenu = findViewById(R.id.lvMenu);
        //menu_Listは配列なので、配列からListに変換
        //Arrays.asList：配列からListへ
        //getStringArray(リソース名)：文字列型の配列を取得する
        //getResource()：アプリ内のリソースを取得する。戻り値はResouce
        //Rクラス。Android側で自動生成、resフォルダの情報をもとにリソースのIDを持ったクラス
        //Resourcesクラス：Rクラスの情報を使ってデータを取り出す役割を持つクラス
        List<String> menuList = Arrays.asList(getResources().getStringArray(R.array.menu_list));
        //ArrayAdopterクラス：配列やListのデータを、ListViewで表示させるためのクラス
        //<String>：＜＞で囲っている部分はジェネリクスと呼ばれる。ArrayAdopterで扱うデータ型を記入する
        //ArrayAdapterクラスのコンストラクタについて、
        //第一引数：MainActivity.this：表示したい画面、今回の指定は今動いている画面
        //第２引数：android.R.layout.simple_list_item_1：1行分をどのような見た目で表示するかを指定するレイアウトID
        //第３引数：menuList：ListViewに表示させたいデータ
        ArrayAdapter<String> adapter = new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, menuList);
        //lvMenu(ListView型)にadapterを設定することでデータを表示できるようにする
        lvMenu.setAdapter(adapter);
        //ListViewの項目がクリックされたときの処理を委譲する（ListItemClickListenerに渡す）
        lvMenu.setOnItemClickListener(new ListItemClickListener());
    }

    // ListViewの項目がクリックされたときの処理
    // OnItemClickListenerインターフェースを実装することで処理を実現できる
    // 1件の処理例
    private class ListItemClickListener implements AdapterView.OnItemClickListener {

        // onItemClickメソッド：ListViewの項目がクリックされたときに自動的に呼び出されるメソッド
        // AdapterView<?> parent：クリックされたViewを管理しているAdapterView（この例ではListView）
        // View view：実際にクリックされた項目
        // int position：クリックされた項目の位置（0番目から始まる）
        // long id：クリックされた項目のID（通常はpositionと同じ値）
        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

            String selectedItem = (String) parent.getItemAtPosition(position);

            OrderConfirmDialogFragment dialogFragment = new OrderConfirmDialogFragment();

            Bundle bundle = new Bundle();
            bundle.putString("item", selectedItem);
            dialogFragment.setArguments(bundle);

            dialogFragment.show(getSupportFragmentManager(), "OrderConfirmDialogFragment");
        }
    }

    //staticなので、MainActivityのインスタンスを生成しなくても呼び出すことができる（MainActivity.OrderConfimDialogFragmentといった感じ）
    //ダイアログ（操作の過程ではい/いいえ/キャンセルを選ぶような画面）要のクラス
    public static class OrderConfirmDialogFragment extends DialogFragment {
        //ダイアログが生成されるときに呼び出されるメソッド
        //@Nullable:アノテーションの一つ、Nullが入る可能性があるよという意味
        @Override
        public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {

            String item = getArguments().getString("item");

            AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());

            builder.setTitle(R.string.dialog_title);

            // ステーキだけ分岐
            if ("ステーキ定食".equals(item)) {

                String[] options = {"レア", "ミディアム", "ウェルダン"};

                builder.setMessage("焼き加減を選んでください");

                builder.setSingleChoiceItems(options, 1, null);

                builder.setPositiveButton("決定", (dialog, which) -> {
                    AlertDialog alertDialog = (AlertDialog) dialog;
                    int selected = alertDialog.getListView().getCheckedItemPosition();

                    String msg = "ステーキ（" + options[selected] + "）を注文しました";
                    Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
                });

                builder.setNegativeButton("キャンセル", (dialog, which) -> {
                    Toast.makeText(getActivity(), "キャンセルしました", Toast.LENGTH_LONG).show();
                });

            } else {

                builder.setMessage(item + "を注文します。よろしいですか。");

                DialogInterface.OnClickListener listener = (dialog, which) -> {
                    String msg;

                    switch (which) {
                        case DialogInterface.BUTTON_POSITIVE:
                            msg = getString(R.string.dialog_ok_toast);
                            break;
                        case DialogInterface.BUTTON_NEGATIVE:
                            msg = getString(R.string.dialog_ng_toast);
                            break;
                        default:
                            msg = getString(R.string.dialog_nu_toast);
                            break;
                    }

                    Toast.makeText(getActivity(), msg, Toast.LENGTH_LONG).show();
                };

                builder.setPositiveButton(R.string.dialog_btn_ok, listener);
                builder.setNegativeButton(R.string.dialog_btn_ng, listener);
                builder.setNeutralButton(R.string.dialog_btn_nu, listener);
            }

            return builder.create();
        }
    }
}

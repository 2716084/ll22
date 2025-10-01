package com.example.ll22;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
  ArrayList<String> list;
  ArrayAdapter<String> adapter;
    private ListView listView;

    ImageView imageView ;
    ArrayList<Integer>imgList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        imageView=findViewById(R.id.image);
        setContentView(R.layout.activity_main);
        listView=findViewById(R.id.list);
        listView.setOnItemClickListener(this);
        list=new ArrayList<>();
        list.add("Daisy");
        list.add("Rose");
        list.add("Narcissus");
        list.add("Orchid");
        list.add("tulip");
        list.add("Lily");
        adapter=new ArrayAdapter<String>(this,android.R.layout.simple_list_item_1,list);
        listView.setAdapter(adapter);
        imgList.add(R.drawable.flower);
        imgList.add(R.drawable.rose);
        imgList.add(R.drawable.spring);
        imgList.add(R.drawable.orchid);
        imgList.add(R.drawable.tulip);
        imgList.add(R.drawable.lily);
    }
    .
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, "item number "+position+ " Clicked !"
                , Toast.LENGTH_SHORT).show();
        imageView.setImageResource(imgList.get(position));


    }
}
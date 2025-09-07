package com.example.fetchdata.Album;

import android.os.Bundle;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fetchdata.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class Albam_MainActivity extends AppCompatActivity {
ListView listView;
ArrayList<String> arrayList;
ArrayAdapter<String> adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_albam_main);

        listView = findViewById(R.id.list_view);
        arrayList = new ArrayList<>();
     adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,arrayList);

     AlbumService albumService = ApiClient.getRetrofit().create(AlbumService.class);
        Call<List<album>> call = albumService.getAlbumData();
        call.enqueue(new Callback<List<album>>() {
            @Override
            public void onResponse(Call<List<album>> call, Response<List<album>> response) {
                if (response.isSuccessful() && response.body() != null){
                    List<album> list = response.body();
                    for (album album:list){
                        arrayList.add("UserId: "+ album.getUserId()+ "\n\n");
                        arrayList.add("Id: " + album.getId() + "\n\n");
                        arrayList.add("Title: "+ album.getTitle() + "\n\n");
                    }
                    adapter.notifyDataSetChanged();
                }else {
                    Toast.makeText(Albam_MainActivity.this, "No Data Found...", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<album>> call, Throwable t) {
                 Toast.makeText(getApplicationContext(),"somer Problem",Toast.LENGTH_SHORT).show();
            }
        });


    }
}
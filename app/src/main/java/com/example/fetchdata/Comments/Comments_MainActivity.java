package com.example.fetchdata.Comments;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.fetchdata.ApiService;
import com.example.fetchdata.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;

public class Comments_MainActivity extends AppCompatActivity {
ListView listView;
private ArrayList<String> arrayList;
private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_comments_main);

        listView = findViewById(R.id.listview);
        arrayList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item,arrayList);
        listView.setAdapter(adapter);


        ApiServicecomm apiServicecomm = ApiClientcom.getRetrofit().create(ApiServicecomm.class);
        Call<List<comments>> call = apiServicecomm.getComments();
        call.enqueue(new Callback<List<comments>>() {
            @Override
            public void onResponse(Call<List<comments>> call, Response<List<comments>> response) {
                if (response.isSuccessful() && response.body() != null){
                    List<comments> comments = response.body();
                    for (comments comments1: comments){
                        arrayList.add("Id: "+ comments1.getId() +"\n\n");
                        arrayList.add("name: "+ comments1.getName() + "\n\n");
                        arrayList.add("email: "+ comments1.getEmail() + "\n\n");
                        arrayList.add("Body: "+ comments1.getBody() + "\n\n");
                    }
                    adapter.notifyDataSetChanged();
                }else {
                    Toast.makeText(getApplicationContext(),"No Data found",Toast.LENGTH_SHORT).show();;

                }
            }

            @Override
            public void onFailure(Call<List<comments>> call, Throwable t) {
            Toast.makeText(getApplicationContext(),"Error",Toast.LENGTH_SHORT).show();
            }
        });

    }
}
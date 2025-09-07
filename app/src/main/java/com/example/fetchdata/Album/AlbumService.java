package com.example.fetchdata.Album;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface AlbumService {
    @GET("albums")
    Call<List<album>> getAlbumData();
}

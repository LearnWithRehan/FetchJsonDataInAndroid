package com.example.fetchdata.Comments;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiServicecomm {
    @GET("comments")
    Call<List<comments>> getComments();
}

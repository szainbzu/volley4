package com.example.volley4.database;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;

public class UserRepository {

    public interface Callback {
        void onResult(ArrayList<User> users);
    }

    public void fetchUsers(Context context, Callback callback) {

        String url = "https://jsonplaceholder.typicode.com/users";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    ArrayList<User> list = new ArrayList<>();

                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            list.add(new User(
                                    obj.getString("name"),
                                    obj.getString("email")
                            ));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    callback.onResult(list);
                },
                error -> error.printStackTrace()
        );

        Volley.newRequestQueue(context).add(request);
    }
}
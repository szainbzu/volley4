package com.example.volley4.database;

import androidx.annotation.NonNull;

public class User {
    public String name;
    public String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @NonNull
    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
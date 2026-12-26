package com.example.r3_shop;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
public class BD {

    public static DatabaseReference root() {
        return FirebaseDatabase.getInstance().getReference();
    }

    public static DatabaseReference usuarios() {
        return root().child("usuarios");
    }

    public static DatabaseReference productos() {
        return root().child("productos");
    }

    public static DatabaseReference favoritos(String uid) {
        return root().child("favoritos").child(uid);
    }

    public static DatabaseReference chats() {
        return root().child("chats");
    }

    public static DatabaseReference usuariosChats(String uid) {
        return root().child("usuariosChats").child(uid);
    }

}

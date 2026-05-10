package com.example.jacksondemo.exception;

public class studentNotFoundException extends RuntimeException{

    public studentNotFoundException(String message){
        super(message);
    }
}

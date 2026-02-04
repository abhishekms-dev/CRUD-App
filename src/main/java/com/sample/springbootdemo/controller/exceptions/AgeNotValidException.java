package com.sample.springbootdemo.controller.exceptions;

public class AgeNotValidException extends RuntimeException{
    public AgeNotValidException(String message) {
        super(message);
    }
}
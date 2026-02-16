package org.example.todoapp.exception;

public class UserNotFound extends RuntimeException {
    public UserNotFound(String message) {

        super(message);
    }
}

package org.example;


/*
    Exceção personalizada para posições inválidas
*/

public class InvalidPositionException extends RuntimeException {
    public InvalidPositionException(String message) {
        super(message);
    }

}

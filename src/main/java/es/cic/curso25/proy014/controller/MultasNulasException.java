package es.cic.curso25.proy014.controller;

public class MultasNulasException extends RuntimeException {

    public MultasNulasException() {

    }

    public MultasNulasException(String message) {
        super(message);
    }

    public MultasNulasException(String message, Throwable throwable) {
        super(message, throwable);
    }
}

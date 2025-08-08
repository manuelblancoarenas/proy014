package es.cic.curso25.proy014.controller;

public class IntentoActualizacionSecurityException extends RuntimeException {

    public IntentoActualizacionSecurityException() {

    }
    
    public IntentoActualizacionSecurityException(String message) {
        super(message);
    }

    public IntentoActualizacionSecurityException(String message, Throwable throwable) {
        super(message, throwable);
    }
}

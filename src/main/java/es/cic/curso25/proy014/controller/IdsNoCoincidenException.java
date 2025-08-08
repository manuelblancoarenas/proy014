package es.cic.curso25.proy014.controller;

public class IdsNoCoincidenException extends RuntimeException {
    
    public IdsNoCoincidenException() {

    }
    
    public IdsNoCoincidenException(String message) {
        super(message);
    }

    public IdsNoCoincidenException(String message, Throwable throwable) {
        super(message, throwable);
    }
}

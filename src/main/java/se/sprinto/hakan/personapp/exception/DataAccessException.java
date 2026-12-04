package se.sprinto.hakan.personapp.exception;

public class DataAccessException extends RuntimeException {

    public DataAccessException(String message, Throwable e) {
        super(message, e);
    }
}

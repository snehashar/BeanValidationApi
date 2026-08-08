package com.ibm.beanvalidation.beanvalidation.utility;

import com.ibm.beanvalidation.beanvalidation.Exception.CEAException;

import jakarta.validation.ConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionControllerAdvice {

    @Autowired
    private Environment environment;


    // Handles general exceptions
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorInfo> exceptionHandler(
            Exception exception) {

        ErrorInfo error = new ErrorInfo();

        error.setErrorMessage(
                environment.getProperty(
                        "General.EXCEPTION_MESSAGE"
                )
        );

        error.setErrorCode(
                HttpStatus.INTERNAL_SERVER_ERROR.value()
        );

        error.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }


    // Handles our custom CEAException
    @ExceptionHandler(CEAException.class)
    public ResponseEntity<ErrorInfo> ceaExceptionHandler(
            CEAException exception) {

        ErrorInfo error = new ErrorInfo();

        error.setErrorMessage(
                environment.getProperty(
                        exception.getMessage()
                )
        );

        error.setErrorCode(
                HttpStatus.NOT_FOUND.value()
        );

        error.setTimestamp(LocalDateTime.now());

        return new ResponseEntity<>(
                error,
                HttpStatus.NOT_FOUND
        );
    }


    // Handles @Valid validation errors
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorInfo> validationExceptionHandler(
            MethodArgumentNotValidException exception) {

        ErrorInfo errorInfo = new ErrorInfo();

        errorInfo.setErrorCode(
                HttpStatus.BAD_REQUEST.value()
        );

        String errorMsg =
                exception.getBindingResult()
                        .getAllErrors()
                        .stream()
                        .map(error -> error.getDefaultMessage())
                        .collect(Collectors.joining(", "));

        errorInfo.setErrorMessage(errorMsg);

        errorInfo.setTimestamp(
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                errorInfo,
                HttpStatus.BAD_REQUEST
        );
    }


    // Handles @Min / @Max validation errors
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorInfo> pathExceptionHandler(
            ConstraintViolationException exception) {

        ErrorInfo errorInfo = new ErrorInfo();

        errorInfo.setErrorCode(
                HttpStatus.BAD_REQUEST.value()
        );

        String errorMsg =
                exception.getConstraintViolations()
                        .stream()
                        .map(error -> error.getMessage())
                        .collect(Collectors.joining(", "));

        errorInfo.setErrorMessage(errorMsg);

        errorInfo.setTimestamp(
                LocalDateTime.now()
        );

        return new ResponseEntity<>(
                errorInfo,
                HttpStatus.BAD_REQUEST
        );
    }
}
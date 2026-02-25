package com.cognity.project_template.config;

import com.cognity.project_template.model.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public Result exceptionHandler(Exception ex) {
        Result response = new Result();

        /* Set Common Fields */
        response.setSuccess(false);
        response.setErrorLevel(1);
        response.setErrorCode(2);
        response.setErrorMessage(ex.getMessage());

        log.error("Exception with cause :{}",ex.getMessage());
        log.error("Exception with code :  {} and message : {}",response.getErrorCode(), response.getErrorMessage());

        return response;
    }

    @ResponseStatus(HttpStatus.OK)
    @ExceptionHandler(value = CustomException.class)
    @ResponseBody
    public Result customExceptionHandler(CustomException ex) {
        Result response = new Result();

        if (ex.getErrorMessage() != null && !ex.getErrorMessage().isEmpty()) {
            response.setErrorMessage(ex.getErrorMessage());
        } else {
            response.setErrorMessage("");
        }

        /* Set Common Fields */
        response.setSuccess(false);
        response.setErrorLevel(1);
        response.setErrorCode(ex.getErrorCode());

        log.error("Custom exception with code :  {} and message : {}",response.getErrorCode(), response.getErrorMessage());

        return response;
    }
}

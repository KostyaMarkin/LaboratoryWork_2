package ru.markin.LaboratoryWork_2.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.markin.LaboratoryWork_2.exception.UnsupportedCodException;
import ru.markin.LaboratoryWork_2.exception.ValidationFailedException;
import ru.markin.LaboratoryWork_2.model.Request;
import ru.markin.LaboratoryWork_2.model.Response;
import ru.markin.LaboratoryWork_2.service.ValidationService;

import java.text.SimpleDateFormat;
import java.util.Date;

@RestController
public class MyController {

    private final ValidationService validationService;

    @Autowired
    public MyController(ValidationService validationService) {
        this.validationService = validationService;
    }

    @PostMapping(value = "/feedback")
    public ResponseEntity<Response> feedBack(@Valid @RequestBody Request request, BindingResult bindingResult){

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");

        Response response = Response.builder()
                .uid(request.getUid())
                .operationId(request.getOperationId())
                .systemTime(simpleDateFormat.format(new Date()).toString())
                .code("success")
                .errorCode("")
                .errorMessage("")
                .build();
        try{
            validationService.isValid(bindingResult);
        } catch (ValidationFailedException e) {
            response.setCode("failed");
            response.setErrorCode("ValidationException");
            response.setErrorMessage("Ошибка валидации");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }catch (UnsupportedCodException e){
            response.setCode("failed");
            response.setErrorCode("ValidationException");
            response.setErrorMessage("не поддерживаемый uid равный 123");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            response.setCode("failed");
            response.setErrorCode("UnknowExceprion");
            response.setErrorMessage("Произошла непредвиденная ошибка");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

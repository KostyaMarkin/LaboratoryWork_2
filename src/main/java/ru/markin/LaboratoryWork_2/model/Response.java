package ru.markin.LaboratoryWork_2.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Response {

    private String uid;
    private String operationId;
    private String systemTime;
    private String code;
    private String errorCode;
    private String errorMessage;
}

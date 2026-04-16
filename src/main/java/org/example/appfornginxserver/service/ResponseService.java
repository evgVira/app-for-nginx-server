package org.example.appfornginxserver.service;

import org.example.appfornginxserver.dto.ResponseDto;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ResponseService {

    public ResponseDto getResponseData() {
        ResponseDto responseDto = new ResponseDto();
        responseDto.setId(UUID.randomUUID().toString());
        responseDto.setData("Hello from spring boot app");
        return responseDto;
    }

}

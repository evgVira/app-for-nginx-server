package org.example.appfornginxserver.controller;

import lombok.RequiredArgsConstructor;
import org.example.appfornginxserver.dto.ResponseDto;
import org.example.appfornginxserver.service.ResponseService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mainController")
@RequiredArgsConstructor
public class MainController {

    private final ResponseService responseService;

    @GetMapping("/getData")
    public ResponseDto getData() {
        return responseService.getResponseData();
    }

}

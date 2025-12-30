package com.example.arrayoperation.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.arrayoperation.dto.ArrayDTO;
import com.example.arrayoperation.dto.ArrayResponse;
import com.example.arrayoperation.service.ArrayService;

@RestController
@RequestMapping("/arrayoperations")
public class ArrayController {
    private final ArrayService arrayService;
    public ArrayController(ArrayService arrayService){
        this.arrayService=arrayService;
    }

    @PostMapping("/sort")
    public ArrayResponse sorting(@RequestBody ArrayDTO arrayDTO){
            return arrayService.modifyArray(arrayDTO);
    }
}

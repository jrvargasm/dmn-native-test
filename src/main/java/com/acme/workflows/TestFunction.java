package com.acme.workflows;

import io.automatiko.engine.api.Functions;

public class TestFunction implements Functions{
    
    public static InputDto createDto(boolean data1, float data2, String data3){
        var dto = new InputDto();
        dto.setData1(data1);
        dto.setData2(data2);
        dto.setData3(data3);
        return dto;
    }
}

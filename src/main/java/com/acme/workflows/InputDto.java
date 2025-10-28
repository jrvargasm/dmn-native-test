package com.acme.workflows;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public class InputDto {
    private boolean data1;
    private float data2;
    private String data3;
    public boolean isData1() {
        return data1;
    }
    public void setData1(boolean data1) {
        this.data1 = data1;
    }
    public float getData2() {
        return data2;
    }
    public void setData2(float data2) {
        this.data2 = data2;
    }
    public String getData3() {
        return data3;
    }
    public void setData3(String data3) {
        this.data3 = data3;
    }
}

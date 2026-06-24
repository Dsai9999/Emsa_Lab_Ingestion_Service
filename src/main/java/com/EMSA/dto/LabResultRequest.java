package com.EMSA.dto;

public class LabResultRequest {

    private String patientId;
    private String patientName;
    private String testName;
    private String result;
    private String source;

    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public String getTestName() { return testName; }
    public String getResult() { return result; }
    public String getSource() { return source; }

    public void setPatientId(String patientId) { this.patientId = patientId; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public void setTestName(String testName) { this.testName = testName; }
    public void setResult(String result) { this.result = result; }
    public void setSource(String source) { this.source = source; }
}
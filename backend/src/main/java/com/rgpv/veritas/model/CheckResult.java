package com.rgpv.veritas.model;

public class CheckResult {
    private final String name;
    private final String status;
    private final String details;

    public CheckResult(String name, String status, String details) {
        this.name = name;
        this.status = status;
        this.details = details;
    }

    public String getName() {
        return name;
    }

    public String getStatus() {
        return status;
    }

    public String getDetails() {
        return details;
    }
}

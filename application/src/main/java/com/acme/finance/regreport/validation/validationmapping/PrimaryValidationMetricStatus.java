package com.acme.finance.regreport.validation.validationmapping;

/** Where a primary validation metric is in its life cycle. */
public enum PrimaryValidationMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryValidationMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

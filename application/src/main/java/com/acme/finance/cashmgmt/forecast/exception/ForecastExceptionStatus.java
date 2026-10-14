package com.acme.finance.cashmgmt.forecast.exception;

/** Where a forecast exception is in its life cycle. */
public enum ForecastExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ForecastExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.policybreach.forecast;

/** Where a policy breach forecast is in its life cycle. */
public enum PolicyBreachForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PolicyBreachForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

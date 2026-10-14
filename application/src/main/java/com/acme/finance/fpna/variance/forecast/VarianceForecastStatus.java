package com.acme.finance.fpna.variance.forecast;

/** Where a variance forecast is in its life cycle. */
public enum VarianceForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VarianceForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

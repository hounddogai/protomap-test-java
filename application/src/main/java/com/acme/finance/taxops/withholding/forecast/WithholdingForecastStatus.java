package com.acme.finance.taxops.withholding.forecast;

/** Where a withholding forecast is in its life cycle. */
public enum WithholdingForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WithholdingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

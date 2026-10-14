package com.acme.finance.cashmgmt.cashposition.forecast;

/** Where a cash position forecast is in its life cycle. */
public enum CashPositionForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CashPositionForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

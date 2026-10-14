package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** Where a strict statutory return forecast is in its life cycle. */
public enum StrictStatutoryReturnForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictStatutoryReturnForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

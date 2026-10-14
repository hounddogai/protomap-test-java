package com.acme.finance.closeops.elimination.notice;

/** Where a elimination forecast is in its life cycle. */
public enum EliminationForecastStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    EliminationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

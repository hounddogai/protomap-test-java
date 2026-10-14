package com.acme.finance.cashmgmt.forecast.bundle;

/** Where a capped forecast batch is in its life cycle. */
public enum CappedForecastBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CappedForecastBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

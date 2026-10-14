package com.acme.finance.cashmgmt.forecast.agreement;

/** Where a adaptive forecast batch is in its life cycle. */
public enum AdaptiveForecastBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveForecastBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

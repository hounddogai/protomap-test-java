package com.acme.finance.cashmgmt.forecast.summary;

/** Where a forecast cycle is in its life cycle. */
public enum ForecastCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ForecastCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

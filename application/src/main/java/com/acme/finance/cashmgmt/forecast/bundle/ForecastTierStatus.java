package com.acme.finance.cashmgmt.forecast.bundle;

/** Where a forecast tier is in its life cycle. */
public enum ForecastTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ForecastTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

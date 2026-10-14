package com.acme.finance.cashmgmt.forecast.target;

/** Where a rolling forecast target is in its life cycle. */
public enum RollingForecastTargetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    RollingForecastTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** Where a forecast milestone is in its life cycle. */
public enum ForecastMilestoneStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ForecastMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

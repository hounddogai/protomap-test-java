package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** Where a weighted forecast segment is in its life cycle. */
public enum WeightedForecastSegmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    WeightedForecastSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.cashmgmt.forecast.policy;

/** Where a primary forecast item is in its life cycle. */
public enum PrimaryForecastItemStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryForecastItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

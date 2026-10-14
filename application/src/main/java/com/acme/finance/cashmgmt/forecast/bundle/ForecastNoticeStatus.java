package com.acme.finance.cashmgmt.forecast.bundle;

/** Where a forecast notice is in its life cycle. */
public enum ForecastNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ForecastNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

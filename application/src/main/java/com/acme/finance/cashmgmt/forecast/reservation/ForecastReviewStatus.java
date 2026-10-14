package com.acme.finance.cashmgmt.forecast.reservation;

/** Where a forecast review is in its life cycle. */
public enum ForecastReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ForecastReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

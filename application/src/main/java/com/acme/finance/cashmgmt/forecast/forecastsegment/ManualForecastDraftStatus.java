package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** Where a manual forecast draft is in its life cycle. */
public enum ManualForecastDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualForecastDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

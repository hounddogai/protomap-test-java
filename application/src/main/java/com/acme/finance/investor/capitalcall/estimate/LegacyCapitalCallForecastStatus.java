package com.acme.finance.investor.capitalcall.estimate;

/** Where a legacy capital call forecast is in its life cycle. */
public enum LegacyCapitalCallForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyCapitalCallForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

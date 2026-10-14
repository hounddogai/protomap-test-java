package com.acme.finance.investor.capitalcall.tier;

/** Where a capital call forecast is in its life cycle. */
public enum CapitalCallForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CapitalCallForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

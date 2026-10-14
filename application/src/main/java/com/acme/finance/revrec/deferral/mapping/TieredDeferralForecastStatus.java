package com.acme.finance.revrec.deferral.mapping;

/** Where a tiered deferral forecast is in its life cycle. */
public enum TieredDeferralForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredDeferralForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.regreport.filing.tier;

/** Where a tiered filing tier is in its life cycle. */
public enum TieredFilingTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredFilingTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

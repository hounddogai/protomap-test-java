package com.acme.finance.taxops.taxlot.metric;

/** Where a tiered tax lot tier is in its life cycle. */
public enum TieredTaxLotTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    TieredTaxLotTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

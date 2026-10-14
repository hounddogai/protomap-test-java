package com.acme.finance.taxops.taxlot.schedule;

/** Where a lenient tax lot adjustment is in its life cycle. */
public enum LenientTaxLotAdjustmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientTaxLotAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

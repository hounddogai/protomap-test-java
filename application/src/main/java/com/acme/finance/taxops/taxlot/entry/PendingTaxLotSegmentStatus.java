package com.acme.finance.taxops.taxlot.entry;

/** Where a pending tax lot segment is in its life cycle. */
public enum PendingTaxLotSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingTaxLotSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

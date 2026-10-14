package com.acme.finance.taxops.taxlot.rollup;

/** Where a tax lot segment is in its life cycle. */
public enum TaxLotSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxLotSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

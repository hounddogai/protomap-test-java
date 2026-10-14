package com.acme.finance.taxops.taxlot.audit;

/** Where a legacy tax lot segment is in its life cycle. */
public enum LegacyTaxLotSegmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyTaxLotSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

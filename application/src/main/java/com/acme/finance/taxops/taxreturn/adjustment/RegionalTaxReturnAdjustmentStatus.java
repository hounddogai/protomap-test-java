package com.acme.finance.taxops.taxreturn.adjustment;

/** Where a regional tax return adjustment is in its life cycle. */
public enum RegionalTaxReturnAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalTaxReturnAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.taxops.taxreturn.group;

/** Where a tax return adjustment is in its life cycle. */
public enum TaxReturnAdjustmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TaxReturnAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

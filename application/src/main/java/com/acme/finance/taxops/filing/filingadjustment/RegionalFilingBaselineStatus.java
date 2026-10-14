package com.acme.finance.taxops.filing.filingadjustment;

/** Where a regional filing baseline is in its life cycle. */
public enum RegionalFilingBaselineStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalFilingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

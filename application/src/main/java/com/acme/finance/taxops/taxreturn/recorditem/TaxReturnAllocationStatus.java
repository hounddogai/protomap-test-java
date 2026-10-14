package com.acme.finance.taxops.taxreturn.recorditem;

/** Where a tax return allocation is in its life cycle. */
public enum TaxReturnAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxReturnAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

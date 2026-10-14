package com.acme.finance.taxops.taxlot.bundle;

/** Where a tax lot allocation is in its life cycle. */
public enum TaxLotAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxLotAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

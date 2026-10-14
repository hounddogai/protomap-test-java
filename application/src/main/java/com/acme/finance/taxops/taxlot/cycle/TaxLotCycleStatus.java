package com.acme.finance.taxops.taxlot.cycle;

/** Where a tax lot cycle is in its life cycle. */
public enum TaxLotCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TaxLotCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.taxops.taxlot.cycle;

/** Where a pending tax lot cycle is in its life cycle. */
public enum PendingTaxLotCycleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PendingTaxLotCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

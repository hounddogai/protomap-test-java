package com.acme.finance.fpna.allocation.variance;

/** Where a weighted allocation ledger is in its life cycle. */
public enum WeightedAllocationLedgerStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedAllocationLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

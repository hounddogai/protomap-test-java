package com.acme.finance.cashmgmt.bankstatement.variance;

/** Where a weighted bank statement snapshot is in its life cycle. */
public enum WeightedBankStatementSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WeightedBankStatementSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

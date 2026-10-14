package com.acme.finance.taxops.withholding.withholdingrule;

/** Where a withholding snapshot is in its life cycle. */
public enum WithholdingSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WithholdingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

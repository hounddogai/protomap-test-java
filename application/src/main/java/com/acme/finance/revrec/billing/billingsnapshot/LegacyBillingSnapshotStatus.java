package com.acme.finance.revrec.billing.billingsnapshot;

/** Where a legacy billing snapshot is in its life cycle. */
public enum LegacyBillingSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyBillingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

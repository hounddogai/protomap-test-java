package com.acme.finance.revrec.billing.target;

/** Where a default billing snapshot is in its life cycle. */
public enum DefaultBillingSnapshotStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultBillingSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

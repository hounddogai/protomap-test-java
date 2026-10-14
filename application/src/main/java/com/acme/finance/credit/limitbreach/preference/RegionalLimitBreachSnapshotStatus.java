package com.acme.finance.credit.limitbreach.preference;

/** Where a regional limit breach snapshot is in its life cycle. */
public enum RegionalLimitBreachSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalLimitBreachSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

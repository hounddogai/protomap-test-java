package com.acme.finance.credit.limitbreach.snapshot;

/** Where a limit breach snapshot is in its life cycle. */
public enum LimitBreachSnapshotStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LimitBreachSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

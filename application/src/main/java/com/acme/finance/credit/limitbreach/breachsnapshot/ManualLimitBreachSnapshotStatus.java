package com.acme.finance.credit.limitbreach.breachsnapshot;

/** Where a manual limit breach snapshot is in its life cycle. */
public enum ManualLimitBreachSnapshotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualLimitBreachSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

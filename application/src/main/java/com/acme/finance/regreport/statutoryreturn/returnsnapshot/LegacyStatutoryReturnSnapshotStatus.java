package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

/** Where a legacy statutory return snapshot is in its life cycle. */
public enum LegacyStatutoryReturnSnapshotStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyStatutoryReturnSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

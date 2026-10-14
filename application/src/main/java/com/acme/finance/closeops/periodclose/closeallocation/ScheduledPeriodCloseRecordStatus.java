package com.acme.finance.closeops.periodclose.closeallocation;

/** Where a scheduled period close record is in its life cycle. */
public enum ScheduledPeriodCloseRecordStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledPeriodCloseRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

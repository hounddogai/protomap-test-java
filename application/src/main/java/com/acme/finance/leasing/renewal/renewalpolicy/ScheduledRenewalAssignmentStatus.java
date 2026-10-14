package com.acme.finance.leasing.renewal.renewalpolicy;

/** Where a scheduled renewal assignment is in its life cycle. */
public enum ScheduledRenewalAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledRenewalAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

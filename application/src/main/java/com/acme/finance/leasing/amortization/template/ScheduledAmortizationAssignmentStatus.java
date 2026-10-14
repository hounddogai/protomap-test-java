package com.acme.finance.leasing.amortization.template;

/** Where a scheduled amortization assignment is in its life cycle. */
public enum ScheduledAmortizationAssignmentStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledAmortizationAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

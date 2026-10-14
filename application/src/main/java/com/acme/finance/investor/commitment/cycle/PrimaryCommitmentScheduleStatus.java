package com.acme.finance.investor.commitment.cycle;

/** Where a primary commitment schedule is in its life cycle. */
public enum PrimaryCommitmentScheduleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryCommitmentScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

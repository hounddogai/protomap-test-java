package com.acme.finance.taxops.withholding.milestone;

/** Where a primary withholding milestone is in its life cycle. */
public enum PrimaryWithholdingMilestoneStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryWithholdingMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

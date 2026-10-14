package com.acme.finance.regreport.statutoryreturn.claim;

/** Where a statutory return milestone is in its life cycle. */
public enum StatutoryReturnMilestoneStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StatutoryReturnMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

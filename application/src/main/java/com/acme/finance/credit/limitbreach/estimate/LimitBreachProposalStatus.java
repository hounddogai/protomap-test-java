package com.acme.finance.credit.limitbreach.estimate;

/** Where a limit breach proposal is in its life cycle. */
public enum LimitBreachProposalStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LimitBreachProposalStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

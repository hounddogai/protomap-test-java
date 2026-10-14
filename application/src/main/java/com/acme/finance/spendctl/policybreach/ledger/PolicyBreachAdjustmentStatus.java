package com.acme.finance.spendctl.policybreach.ledger;

/** Where a policy breach adjustment is in its life cycle. */
public enum PolicyBreachAdjustmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PolicyBreachAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

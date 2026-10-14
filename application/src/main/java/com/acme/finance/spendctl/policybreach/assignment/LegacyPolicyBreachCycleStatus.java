package com.acme.finance.spendctl.policybreach.assignment;

/** Where a legacy policy breach cycle is in its life cycle. */
public enum LegacyPolicyBreachCycleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyPolicyBreachCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

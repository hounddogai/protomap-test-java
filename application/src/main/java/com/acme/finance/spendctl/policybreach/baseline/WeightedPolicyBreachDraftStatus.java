package com.acme.finance.spendctl.policybreach.baseline;

/** Where a weighted policy breach draft is in its life cycle. */
public enum WeightedPolicyBreachDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    WeightedPolicyBreachDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

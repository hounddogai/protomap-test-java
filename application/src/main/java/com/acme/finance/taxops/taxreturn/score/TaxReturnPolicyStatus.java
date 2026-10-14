package com.acme.finance.taxops.taxreturn.score;

/** Where a tax return policy is in its life cycle. */
public enum TaxReturnPolicyStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    TaxReturnPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

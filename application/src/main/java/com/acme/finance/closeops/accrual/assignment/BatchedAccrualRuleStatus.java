package com.acme.finance.closeops.accrual.assignment;

/** Where a batched accrual rule is in its life cycle. */
public enum BatchedAccrualRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedAccrualRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

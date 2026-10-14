package com.acme.finance.spendctl.approvalchain.chainassignment;

/** Where a approval chain adjustment is in its life cycle. */
public enum ApprovalChainAdjustmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ApprovalChainAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.approvalchain.chainassignment;

/** Where a batched approval chain assignment is in its life cycle. */
public enum BatchedApprovalChainAssignmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedApprovalChainAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

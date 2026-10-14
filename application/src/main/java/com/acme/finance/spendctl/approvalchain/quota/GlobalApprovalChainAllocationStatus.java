package com.acme.finance.spendctl.approvalchain.quota;

/** Where a global approval chain allocation is in its life cycle. */
public enum GlobalApprovalChainAllocationStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    GlobalApprovalChainAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

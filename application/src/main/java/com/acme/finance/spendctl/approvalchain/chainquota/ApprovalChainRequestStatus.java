package com.acme.finance.spendctl.approvalchain.chainquota;

/** Where a approval chain request is in its life cycle. */
public enum ApprovalChainRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ApprovalChainRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

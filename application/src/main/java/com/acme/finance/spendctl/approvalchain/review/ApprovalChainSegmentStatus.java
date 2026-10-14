package com.acme.finance.spendctl.approvalchain.review;

/** Where a approval chain segment is in its life cycle. */
public enum ApprovalChainSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ApprovalChainSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

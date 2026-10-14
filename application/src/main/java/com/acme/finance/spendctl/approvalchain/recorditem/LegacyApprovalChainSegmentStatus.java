package com.acme.finance.spendctl.approvalchain.recorditem;

/** Where a legacy approval chain segment is in its life cycle. */
public enum LegacyApprovalChainSegmentStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyApprovalChainSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

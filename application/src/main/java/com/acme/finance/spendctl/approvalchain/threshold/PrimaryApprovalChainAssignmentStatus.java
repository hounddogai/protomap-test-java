package com.acme.finance.spendctl.approvalchain.threshold;

/** Where a primary approval chain assignment is in its life cycle. */
public enum PrimaryApprovalChainAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PrimaryApprovalChainAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

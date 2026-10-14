package com.acme.finance.spendctl.approvalchain.snapshot;

/** Where a pending approval chain review is in its life cycle. */
public enum PendingApprovalChainReviewStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingApprovalChainReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

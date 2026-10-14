package com.acme.finance.spendctl.approvalchain.forecast;

/** Where a approval chain claim is in its life cycle. */
public enum ApprovalChainClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ApprovalChainClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

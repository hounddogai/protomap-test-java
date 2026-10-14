package com.acme.finance.spendctl.approvalchain.overrideitem;

/** Where a manual approval chain claim is in its life cycle. */
public enum ManualApprovalChainClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualApprovalChainClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

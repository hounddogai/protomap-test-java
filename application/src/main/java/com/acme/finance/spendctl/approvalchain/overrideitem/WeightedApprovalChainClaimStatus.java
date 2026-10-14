package com.acme.finance.spendctl.approvalchain.overrideitem;

/** Where a weighted approval chain claim is in its life cycle. */
public enum WeightedApprovalChainClaimStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedApprovalChainClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

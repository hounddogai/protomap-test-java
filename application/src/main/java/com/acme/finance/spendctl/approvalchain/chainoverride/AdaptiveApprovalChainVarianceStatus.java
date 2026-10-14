package com.acme.finance.spendctl.approvalchain.chainoverride;

/** Where a adaptive approval chain variance is in its life cycle. */
public enum AdaptiveApprovalChainVarianceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveApprovalChainVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

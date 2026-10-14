package com.acme.finance.spendctl.approvalchain.snapshot;

/** Where a tiered approval chain review is in its life cycle. */
public enum TieredApprovalChainReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredApprovalChainReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

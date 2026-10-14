package com.acme.finance.spendctl.approvalchain.review;

/** Where a approval chain review is in its life cycle. */
public enum ApprovalChainReviewStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

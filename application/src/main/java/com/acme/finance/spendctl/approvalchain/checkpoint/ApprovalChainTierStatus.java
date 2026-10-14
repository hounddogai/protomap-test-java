package com.acme.finance.spendctl.approvalchain.checkpoint;

/** Where a approval chain tier is in its life cycle. */
public enum ApprovalChainTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

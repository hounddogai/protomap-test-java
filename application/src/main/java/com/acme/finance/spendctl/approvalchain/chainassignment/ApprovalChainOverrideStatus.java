package com.acme.finance.spendctl.approvalchain.chainassignment;

/** Where a approval chain override is in its life cycle. */
public enum ApprovalChainOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

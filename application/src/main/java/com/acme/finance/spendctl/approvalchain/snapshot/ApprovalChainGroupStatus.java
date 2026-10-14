package com.acme.finance.spendctl.approvalchain.snapshot;

/** Where a approval chain group is in its life cycle. */
public enum ApprovalChainGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

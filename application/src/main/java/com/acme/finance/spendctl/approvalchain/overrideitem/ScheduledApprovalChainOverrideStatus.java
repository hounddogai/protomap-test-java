package com.acme.finance.spendctl.approvalchain.overrideitem;

/** Where a scheduled approval chain override is in its life cycle. */
public enum ScheduledApprovalChainOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledApprovalChainOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

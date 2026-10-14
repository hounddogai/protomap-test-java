package com.acme.finance.spendctl.approvalchain.recorditem;

/** Where a approval chain record is in its life cycle. */
public enum ApprovalChainRecordStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

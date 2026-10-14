package com.acme.finance.spendctl.approvalchain.recorditem;

/** Where a approval chain slot is in its life cycle. */
public enum ApprovalChainSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ApprovalChainSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

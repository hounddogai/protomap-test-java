package com.acme.finance.spendctl.approvalchain.overrideitem;

/** Where a approval chain snapshot is in its life cycle. */
public enum ApprovalChainSnapshotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ApprovalChainSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

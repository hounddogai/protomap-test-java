package com.acme.finance.spendctl.approvalchain.summary;

/** Where a global approval chain adjustment is in its life cycle. */
public enum GlobalApprovalChainAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalApprovalChainAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

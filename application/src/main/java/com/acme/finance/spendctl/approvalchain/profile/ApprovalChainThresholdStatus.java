package com.acme.finance.spendctl.approvalchain.profile;

/** Where a approval chain threshold is in its life cycle. */
public enum ApprovalChainThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ApprovalChainThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

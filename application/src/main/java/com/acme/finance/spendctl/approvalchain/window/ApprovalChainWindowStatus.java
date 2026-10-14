package com.acme.finance.spendctl.approvalchain.window;

/** Where a approval chain window is in its life cycle. */
public enum ApprovalChainWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ApprovalChainWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

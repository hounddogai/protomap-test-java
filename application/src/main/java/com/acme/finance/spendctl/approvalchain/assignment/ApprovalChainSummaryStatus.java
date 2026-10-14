package com.acme.finance.spendctl.approvalchain.assignment;

/** Where a approval chain summary is in its life cycle. */
public enum ApprovalChainSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ApprovalChainSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

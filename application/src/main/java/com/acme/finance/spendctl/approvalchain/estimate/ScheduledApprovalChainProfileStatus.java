package com.acme.finance.spendctl.approvalchain.estimate;

/** Where a scheduled approval chain profile is in its life cycle. */
public enum ScheduledApprovalChainProfileStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledApprovalChainProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

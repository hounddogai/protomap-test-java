package com.acme.finance.spendctl.approvalchain.threshold;

/** Where a adaptive approval chain threshold is in its life cycle. */
public enum AdaptiveApprovalChainThresholdStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveApprovalChainThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

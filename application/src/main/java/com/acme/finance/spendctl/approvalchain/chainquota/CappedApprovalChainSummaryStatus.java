package com.acme.finance.spendctl.approvalchain.chainquota;

/** Where a capped approval chain summary is in its life cycle. */
public enum CappedApprovalChainSummaryStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    CappedApprovalChainSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

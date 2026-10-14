package com.acme.finance.spendctl.approvalchain.summary;

/** Where a strict approval chain summary is in its life cycle. */
public enum StrictApprovalChainSummaryStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    StrictApprovalChainSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

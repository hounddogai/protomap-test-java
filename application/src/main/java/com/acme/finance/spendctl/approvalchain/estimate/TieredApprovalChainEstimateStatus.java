package com.acme.finance.spendctl.approvalchain.estimate;

/** Where a tiered approval chain estimate is in its life cycle. */
public enum TieredApprovalChainEstimateStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    TieredApprovalChainEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

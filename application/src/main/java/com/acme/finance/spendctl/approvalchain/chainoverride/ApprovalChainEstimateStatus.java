package com.acme.finance.spendctl.approvalchain.chainoverride;

/** Where a approval chain estimate is in its life cycle. */
public enum ApprovalChainEstimateStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ApprovalChainEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

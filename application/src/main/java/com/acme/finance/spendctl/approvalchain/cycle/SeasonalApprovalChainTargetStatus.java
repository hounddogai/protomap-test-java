package com.acme.finance.spendctl.approvalchain.cycle;

/** Where a seasonal approval chain target is in its life cycle. */
public enum SeasonalApprovalChainTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalApprovalChainTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

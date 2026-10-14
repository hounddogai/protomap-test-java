package com.acme.finance.spendctl.approvalchain.chainoverride;

/** Where a batched approval chain override is in its life cycle. */
public enum BatchedApprovalChainOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedApprovalChainOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

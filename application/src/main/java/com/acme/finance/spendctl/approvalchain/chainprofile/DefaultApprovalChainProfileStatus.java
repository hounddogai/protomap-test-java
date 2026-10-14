package com.acme.finance.spendctl.approvalchain.chainprofile;

/** Where a default approval chain profile is in its life cycle. */
public enum DefaultApprovalChainProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultApprovalChainProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

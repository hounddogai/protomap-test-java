package com.acme.finance.spendctl.approvalchain.chainprofile;

/** Where a global approval chain profile is in its life cycle. */
public enum GlobalApprovalChainProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalApprovalChainProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

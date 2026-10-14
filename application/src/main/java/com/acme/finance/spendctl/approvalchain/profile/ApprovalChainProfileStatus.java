package com.acme.finance.spendctl.approvalchain.profile;

/** Where a approval chain profile is in its life cycle. */
public enum ApprovalChainProfileStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

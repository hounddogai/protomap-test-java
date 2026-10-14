package com.acme.finance.spendctl.approvalchain.chainoverride;

/** Where a approval chain milestone is in its life cycle. */
public enum ApprovalChainMilestoneStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

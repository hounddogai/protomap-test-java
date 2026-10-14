package com.acme.finance.spendctl.approvalchain.recorditem;

/** Where a approval chain plan is in its life cycle. */
public enum ApprovalChainPlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

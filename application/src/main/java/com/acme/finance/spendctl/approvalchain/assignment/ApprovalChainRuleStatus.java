package com.acme.finance.spendctl.approvalchain.assignment;

/** Where a approval chain rule is in its life cycle. */
public enum ApprovalChainRuleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ApprovalChainRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

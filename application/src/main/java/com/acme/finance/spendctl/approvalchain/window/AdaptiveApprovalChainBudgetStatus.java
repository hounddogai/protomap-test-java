package com.acme.finance.spendctl.approvalchain.window;

/** Where a adaptive approval chain budget is in its life cycle. */
public enum AdaptiveApprovalChainBudgetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveApprovalChainBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.approvalchain.variance;

/** Where a approval chain budget is in its life cycle. */
public enum ApprovalChainBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ApprovalChainBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

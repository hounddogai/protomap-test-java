package com.acme.finance.credit.creditline.linegroup;

/** Where a credit line budget is in its life cycle. */
public enum CreditLineBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CreditLineBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

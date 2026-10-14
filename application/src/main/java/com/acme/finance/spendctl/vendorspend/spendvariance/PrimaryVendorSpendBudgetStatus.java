package com.acme.finance.spendctl.vendorspend.spendvariance;

/** Where a primary vendor spend budget is in its life cycle. */
public enum PrimaryVendorSpendBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PrimaryVendorSpendBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

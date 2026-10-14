package com.acme.finance.leasing.amortization.group;

/** Where a amortization budget is in its life cycle. */
public enum AmortizationBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AmortizationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

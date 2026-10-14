package com.acme.finance.investor.distribution.budget;

/** Where a seasonal distribution budget is in its life cycle. */
public enum SeasonalDistributionBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalDistributionBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

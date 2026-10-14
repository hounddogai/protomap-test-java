package com.acme.finance.spendctl.policybreach.plan;

/** Where a seasonal policy breach budget is in its life cycle. */
public enum SeasonalPolicyBreachBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalPolicyBreachBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

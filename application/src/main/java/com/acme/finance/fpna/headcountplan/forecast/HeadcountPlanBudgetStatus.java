package com.acme.finance.fpna.headcountplan.forecast;

/** Where a headcount plan budget is in its life cycle. */
public enum HeadcountPlanBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    HeadcountPlanBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

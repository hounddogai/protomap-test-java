package com.acme.finance.fpna.headcountplan.bundle;

/** Where a primary headcount plan budget is in its life cycle. */
public enum PrimaryHeadcountPlanBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryHeadcountPlanBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.fpna.headcountplan.bundle;

/** Where a fallback headcount plan budget is in its life cycle. */
public enum FallbackHeadcountPlanBudgetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackHeadcountPlanBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

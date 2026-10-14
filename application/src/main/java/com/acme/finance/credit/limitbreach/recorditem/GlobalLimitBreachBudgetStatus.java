package com.acme.finance.credit.limitbreach.recorditem;

/** Where a global limit breach budget is in its life cycle. */
public enum GlobalLimitBreachBudgetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalLimitBreachBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.credit.limitbreach.breachbundle;

/** Where a limit breach budget is in its life cycle. */
public enum LimitBreachBudgetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LimitBreachBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

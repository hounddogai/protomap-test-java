package com.acme.finance.spendctl.policybreach.breachmetric;

/** Where a policy breach budget is in its life cycle. */
public enum PolicyBreachBudgetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PolicyBreachBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.spendlimit.budget;

/** Where a spend limit budget is in its life cycle. */
public enum SpendLimitBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

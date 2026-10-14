package com.acme.finance.revrec.billing.metric;

/** Where a regional billing budget is in its life cycle. */
public enum RegionalBillingBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RegionalBillingBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

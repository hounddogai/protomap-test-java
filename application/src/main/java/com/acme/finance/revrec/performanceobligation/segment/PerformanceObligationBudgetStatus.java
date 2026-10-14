package com.acme.finance.revrec.performanceobligation.segment;

/** Where a performance obligation budget is in its life cycle. */
public enum PerformanceObligationBudgetStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PerformanceObligationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

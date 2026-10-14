package com.acme.finance.closeops.reconciliation.rollup;

/** Where a batched reconciliation forecast is in its life cycle. */
public enum BatchedReconciliationForecastStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedReconciliationForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.closeops.reconciliation.rule;

/** Where a seasonal reconciliation override is in its life cycle. */
public enum SeasonalReconciliationOverrideStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalReconciliationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

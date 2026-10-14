package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** Where a legacy reconciliation variance is in its life cycle. */
public enum LegacyReconciliationVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyReconciliationVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

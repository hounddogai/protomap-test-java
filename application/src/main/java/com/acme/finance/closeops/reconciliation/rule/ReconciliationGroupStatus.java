package com.acme.finance.closeops.reconciliation.rule;

/** Where a reconciliation group is in its life cycle. */
public enum ReconciliationGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ReconciliationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

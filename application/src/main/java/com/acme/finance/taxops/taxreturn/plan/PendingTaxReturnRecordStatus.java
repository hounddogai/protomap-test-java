package com.acme.finance.taxops.taxreturn.plan;

/** Where a pending tax return record is in its life cycle. */
public enum PendingTaxReturnRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingTaxReturnRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

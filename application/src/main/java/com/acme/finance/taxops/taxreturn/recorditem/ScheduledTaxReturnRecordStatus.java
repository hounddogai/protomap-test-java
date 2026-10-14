package com.acme.finance.taxops.taxreturn.recorditem;

/** Where a scheduled tax return record is in its life cycle. */
public enum ScheduledTaxReturnRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledTaxReturnRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

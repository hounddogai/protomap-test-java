package com.acme.finance.spendctl.policybreach.overrideitem;

/** Where a policy breach record is in its life cycle. */
public enum PolicyBreachRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PolicyBreachRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

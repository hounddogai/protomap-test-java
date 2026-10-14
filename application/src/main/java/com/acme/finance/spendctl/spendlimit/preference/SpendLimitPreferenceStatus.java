package com.acme.finance.spendctl.spendlimit.preference;

/** Where a spend limit preference is in its life cycle. */
public enum SpendLimitPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

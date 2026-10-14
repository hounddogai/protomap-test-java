package com.acme.finance.spendctl.spendlimit.rule;

/** Where a global spend limit request is in its life cycle. */
public enum GlobalSpendLimitRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalSpendLimitRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

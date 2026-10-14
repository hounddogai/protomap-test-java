package com.acme.finance.spendctl.spendlimit.limitpreference;

/** Where a spend limit score is in its life cycle. */
public enum SpendLimitScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.spendctl.spendlimit.proposal;

/** Where a primary spend limit quota is in its life cycle. */
public enum PrimarySpendLimitQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimarySpendLimitQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

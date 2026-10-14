package com.acme.finance.spendctl.spendlimit.bundle;

/** Where a fallback spend limit bundle is in its life cycle. */
public enum FallbackSpendLimitBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackSpendLimitBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

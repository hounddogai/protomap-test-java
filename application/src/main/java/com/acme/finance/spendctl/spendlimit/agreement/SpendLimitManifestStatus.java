package com.acme.finance.spendctl.spendlimit.agreement;

/** Where a spend limit manifest is in its life cycle. */
public enum SpendLimitManifestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SpendLimitManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

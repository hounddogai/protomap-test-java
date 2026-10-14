package com.acme.finance.spendctl.spendlimit.limitrule;

/** Where a legacy spend limit window is in its life cycle. */
public enum LegacySpendLimitWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacySpendLimitWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

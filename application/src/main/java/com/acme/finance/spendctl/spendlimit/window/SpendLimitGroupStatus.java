package com.acme.finance.spendctl.spendlimit.window;

/** Where a spend limit group is in its life cycle. */
public enum SpendLimitGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SpendLimitGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

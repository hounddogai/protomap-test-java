package com.acme.finance.spendctl.spendlimit.notice;

/** Where a default spend limit quota is in its life cycle. */
public enum DefaultSpendLimitQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultSpendLimitQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

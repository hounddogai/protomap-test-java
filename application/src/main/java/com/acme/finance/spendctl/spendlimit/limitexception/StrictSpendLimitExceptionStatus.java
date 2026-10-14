package com.acme.finance.spendctl.spendlimit.limitexception;

/** Where a strict spend limit exception is in its life cycle. */
public enum StrictSpendLimitExceptionStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictSpendLimitExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

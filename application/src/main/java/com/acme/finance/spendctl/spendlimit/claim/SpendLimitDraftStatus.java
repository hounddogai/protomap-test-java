package com.acme.finance.spendctl.spendlimit.claim;

/** Where a spend limit draft is in its life cycle. */
public enum SpendLimitDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SpendLimitDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

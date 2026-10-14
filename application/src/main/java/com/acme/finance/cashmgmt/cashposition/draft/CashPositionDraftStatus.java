package com.acme.finance.cashmgmt.cashposition.draft;

/** Where a cash position draft is in its life cycle. */
public enum CashPositionDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CashPositionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

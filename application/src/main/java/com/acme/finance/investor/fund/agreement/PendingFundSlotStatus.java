package com.acme.finance.investor.fund.agreement;

/** Where a pending fund slot is in its life cycle. */
public enum PendingFundSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingFundSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

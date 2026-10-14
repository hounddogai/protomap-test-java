package com.acme.finance.investor.fund.snapshot;

/** Where a legacy fund target is in its life cycle. */
public enum LegacyFundTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LegacyFundTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.investor.fund.batch;

/** Where a lenient fund batch is in its life cycle. */
public enum LenientFundBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientFundBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

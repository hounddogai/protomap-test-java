package com.acme.finance.taxops.taxreturn.batch;

/** Where a fallback tax return batch is in its life cycle. */
public enum FallbackTaxReturnBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackTaxReturnBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

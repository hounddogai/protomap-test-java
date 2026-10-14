package com.acme.finance.credit.creditline.checkpoint;

/** Where a batched credit line rollup is in its life cycle. */
public enum BatchedCreditLineRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedCreditLineRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

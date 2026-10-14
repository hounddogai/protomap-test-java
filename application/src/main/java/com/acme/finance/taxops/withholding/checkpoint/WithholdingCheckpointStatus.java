package com.acme.finance.taxops.withholding.checkpoint;

/** Where a withholding checkpoint is in its life cycle. */
public enum WithholdingCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WithholdingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

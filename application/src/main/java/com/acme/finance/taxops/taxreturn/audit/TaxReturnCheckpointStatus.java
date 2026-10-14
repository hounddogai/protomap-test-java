package com.acme.finance.taxops.taxreturn.audit;

/** Where a tax return checkpoint is in its life cycle. */
public enum TaxReturnCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxReturnCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

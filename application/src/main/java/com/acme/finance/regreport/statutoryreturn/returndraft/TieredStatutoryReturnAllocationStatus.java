package com.acme.finance.regreport.statutoryreturn.returndraft;

/** Where a tiered statutory return allocation is in its life cycle. */
public enum TieredStatutoryReturnAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredStatutoryReturnAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

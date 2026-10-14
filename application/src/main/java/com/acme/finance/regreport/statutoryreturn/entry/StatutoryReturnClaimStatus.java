package com.acme.finance.regreport.statutoryreturn.entry;

/** Where a statutory return claim is in its life cycle. */
public enum StatutoryReturnClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StatutoryReturnClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

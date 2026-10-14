package com.acme.finance.regreport.statutoryreturn.metric;

/** Where a statutory return slot is in its life cycle. */
public enum StatutoryReturnSlotStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StatutoryReturnSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

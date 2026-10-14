package com.acme.finance.revrec.standaloneprice.bundle;

/** Where a pending standalone price tier is in its life cycle. */
public enum PendingStandalonePriceTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingStandalonePriceTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.standaloneprice.pricetarget;

/** Where a primary standalone price target is in its life cycle. */
public enum PrimaryStandalonePriceTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryStandalonePriceTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

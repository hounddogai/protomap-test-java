package com.acme.finance.revrec.standaloneprice.target;

/** Where a standalone price group is in its life cycle. */
public enum StandalonePriceGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StandalonePriceGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

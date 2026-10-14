package com.acme.finance.revrec.standaloneprice.bundle;

/** Where a rolling standalone price score is in its life cycle. */
public enum RollingStandalonePriceScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RollingStandalonePriceScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

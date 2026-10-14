package com.acme.finance.revrec.standaloneprice.score;

/** Where a primary standalone price score is in its life cycle. */
public enum PrimaryStandalonePriceScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryStandalonePriceScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

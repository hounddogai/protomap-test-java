package com.acme.finance.revrec.standaloneprice.pricequota;

/** Where a primary standalone price review is in its life cycle. */
public enum PrimaryStandalonePriceReviewStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryStandalonePriceReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

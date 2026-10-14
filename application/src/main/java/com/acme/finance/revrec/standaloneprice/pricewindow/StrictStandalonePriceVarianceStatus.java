package com.acme.finance.revrec.standaloneprice.pricewindow;

/** Where a strict standalone price variance is in its life cycle. */
public enum StrictStandalonePriceVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictStandalonePriceVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

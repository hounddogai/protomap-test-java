package com.acme.finance.revrec.standaloneprice.pricewindow;

/** Where a seasonal standalone price window is in its life cycle. */
public enum SeasonalStandalonePriceWindowStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalStandalonePriceWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

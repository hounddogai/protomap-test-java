package com.acme.finance.revrec.standaloneprice.metric;

/** Where a standalone price metric is in its life cycle. */
public enum StandalonePriceMetricStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StandalonePriceMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

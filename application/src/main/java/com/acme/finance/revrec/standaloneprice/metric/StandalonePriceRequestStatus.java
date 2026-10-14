package com.acme.finance.revrec.standaloneprice.metric;

/** Where a standalone price request is in its life cycle. */
public enum StandalonePriceRequestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StandalonePriceRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.revrec.standaloneprice.preference;

/** Where a manual standalone price tier is in its life cycle. */
public enum ManualStandalonePriceTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualStandalonePriceTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

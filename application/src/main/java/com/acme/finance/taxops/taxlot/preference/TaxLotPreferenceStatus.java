package com.acme.finance.taxops.taxlot.preference;

/** Where a tax lot preference is in its life cycle. */
public enum TaxLotPreferenceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxLotPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

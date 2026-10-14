package com.acme.finance.taxops.taxlot.profile;

/** Where a tax lot reservation is in its life cycle. */
public enum TaxLotReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TaxLotReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

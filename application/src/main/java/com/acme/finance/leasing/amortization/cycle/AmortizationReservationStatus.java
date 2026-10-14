package com.acme.finance.leasing.amortization.cycle;

/** Where a amortization reservation is in its life cycle. */
public enum AmortizationReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AmortizationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

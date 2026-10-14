package com.acme.finance.leasing.amortization.reservation;

/** Where a weighted amortization reservation is in its life cycle. */
public enum WeightedAmortizationReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedAmortizationReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.paymentschedule.score;

/** Where a payment schedule reservation is in its life cycle. */
public enum PaymentScheduleReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PaymentScheduleReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

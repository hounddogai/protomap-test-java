package com.acme.finance.leasing.paymentschedule.baseline;

/** Where a payment schedule baseline is in its life cycle. */
public enum PaymentScheduleBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PaymentScheduleBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

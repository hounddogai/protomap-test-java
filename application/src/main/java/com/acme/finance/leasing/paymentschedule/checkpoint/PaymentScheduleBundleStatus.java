package com.acme.finance.leasing.paymentschedule.checkpoint;

/** Where a payment schedule bundle is in its life cycle. */
public enum PaymentScheduleBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PaymentScheduleBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

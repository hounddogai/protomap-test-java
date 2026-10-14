package com.acme.finance.leasing.paymentschedule.preference;

/** Where a payment schedule preference is in its life cycle. */
public enum PaymentSchedulePreferenceStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentSchedulePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

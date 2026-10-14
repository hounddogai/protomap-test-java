package com.acme.finance.leasing.paymentschedule.target;

/** Where a payment schedule target is in its life cycle. */
public enum PaymentScheduleTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

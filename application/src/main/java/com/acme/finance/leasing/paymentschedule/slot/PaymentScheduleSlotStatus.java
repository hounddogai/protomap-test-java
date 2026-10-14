package com.acme.finance.leasing.paymentschedule.slot;

/** Where a payment schedule slot is in its life cycle. */
public enum PaymentScheduleSlotStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.paymentschedule.item;

/** Where a payment schedule item is in its life cycle. */
public enum PaymentScheduleItemStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

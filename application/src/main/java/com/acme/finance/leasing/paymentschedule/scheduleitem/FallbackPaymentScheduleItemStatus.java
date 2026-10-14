package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** Where a fallback payment schedule item is in its life cycle. */
public enum FallbackPaymentScheduleItemStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    FallbackPaymentScheduleItemStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

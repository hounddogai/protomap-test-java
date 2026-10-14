package com.acme.finance.leasing.paymentschedule.scheduleitem;

/** Where a batched payment schedule request is in its life cycle. */
public enum BatchedPaymentScheduleRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    BatchedPaymentScheduleRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

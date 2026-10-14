package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** Where a pending payment schedule request is in its life cycle. */
public enum PendingPaymentScheduleRequestStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingPaymentScheduleRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

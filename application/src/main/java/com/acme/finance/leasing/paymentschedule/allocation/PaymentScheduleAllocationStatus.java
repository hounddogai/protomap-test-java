package com.acme.finance.leasing.paymentschedule.allocation;

/** Where a payment schedule allocation is in its life cycle. */
public enum PaymentScheduleAllocationStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

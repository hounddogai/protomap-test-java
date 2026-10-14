package com.acme.finance.leasing.paymentschedule.group;

/** Where a payment schedule record is in its life cycle. */
public enum PaymentScheduleRecordStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

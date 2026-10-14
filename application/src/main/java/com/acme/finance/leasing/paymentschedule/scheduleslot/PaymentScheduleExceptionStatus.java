package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** Where a payment schedule exception is in its life cycle. */
public enum PaymentScheduleExceptionStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PaymentScheduleExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

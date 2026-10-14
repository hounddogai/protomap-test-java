package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** Where a payment schedule plan is in its life cycle. */
public enum PaymentSchedulePlanStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PaymentSchedulePlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

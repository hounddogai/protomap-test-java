package com.acme.finance.leasing.paymentschedule.score;

/** Where a payment schedule score is in its life cycle. */
public enum PaymentScheduleScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PaymentScheduleScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

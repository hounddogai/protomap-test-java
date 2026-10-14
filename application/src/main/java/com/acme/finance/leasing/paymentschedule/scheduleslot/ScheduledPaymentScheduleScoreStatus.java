package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** Where a scheduled payment schedule score is in its life cycle. */
public enum ScheduledPaymentScheduleScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ScheduledPaymentScheduleScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

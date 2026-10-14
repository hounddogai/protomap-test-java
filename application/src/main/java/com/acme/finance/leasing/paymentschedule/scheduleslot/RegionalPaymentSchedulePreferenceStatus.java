package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** Where a regional payment schedule preference is in its life cycle. */
public enum RegionalPaymentSchedulePreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalPaymentSchedulePreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

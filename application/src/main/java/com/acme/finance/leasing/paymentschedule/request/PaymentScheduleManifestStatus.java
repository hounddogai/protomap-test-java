package com.acme.finance.leasing.paymentschedule.request;

/** Where a payment schedule manifest is in its life cycle. */
public enum PaymentScheduleManifestStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PaymentScheduleManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

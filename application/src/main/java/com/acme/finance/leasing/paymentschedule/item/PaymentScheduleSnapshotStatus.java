package com.acme.finance.leasing.paymentschedule.item;

/** Where a payment schedule snapshot is in its life cycle. */
public enum PaymentScheduleSnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PaymentScheduleSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

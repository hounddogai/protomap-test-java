package com.acme.finance.leasing.paymentschedule.group;

/** Where a payment schedule group is in its life cycle. */
public enum PaymentScheduleGroupStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PaymentScheduleGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

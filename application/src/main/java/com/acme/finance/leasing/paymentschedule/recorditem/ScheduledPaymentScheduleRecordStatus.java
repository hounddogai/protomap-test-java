package com.acme.finance.leasing.paymentschedule.recorditem;

/** Where a scheduled payment schedule record is in its life cycle. */
public enum ScheduledPaymentScheduleRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledPaymentScheduleRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

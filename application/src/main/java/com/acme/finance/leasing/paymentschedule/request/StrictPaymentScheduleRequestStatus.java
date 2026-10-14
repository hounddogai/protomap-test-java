package com.acme.finance.leasing.paymentschedule.request;

/** Where a strict payment schedule request is in its life cycle. */
public enum StrictPaymentScheduleRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StrictPaymentScheduleRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

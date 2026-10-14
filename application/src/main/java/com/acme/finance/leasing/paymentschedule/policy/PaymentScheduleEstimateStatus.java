package com.acme.finance.leasing.paymentschedule.policy;

/** Where a payment schedule estimate is in its life cycle. */
public enum PaymentScheduleEstimateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentScheduleEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

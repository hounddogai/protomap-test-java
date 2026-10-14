package com.acme.finance.leasing.paymentschedule.rollup;

/** Where a payment schedule rollup is in its life cycle. */
public enum PaymentScheduleRollupStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentScheduleRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.paymentschedule.window;

/** Where a payment schedule window is in its life cycle. */
public enum PaymentScheduleWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentScheduleWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

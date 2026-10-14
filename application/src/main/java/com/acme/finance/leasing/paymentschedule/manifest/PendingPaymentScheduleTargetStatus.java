package com.acme.finance.leasing.paymentschedule.manifest;

/** Where a pending payment schedule target is in its life cycle. */
public enum PendingPaymentScheduleTargetStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PendingPaymentScheduleTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.paymentschedule.target;

/** Where a payment schedule claim is in its life cycle. */
public enum PaymentScheduleClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentScheduleClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

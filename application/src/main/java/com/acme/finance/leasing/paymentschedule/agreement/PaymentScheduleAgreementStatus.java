package com.acme.finance.leasing.paymentschedule.agreement;

/** Where a payment schedule agreement is in its life cycle. */
public enum PaymentScheduleAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentScheduleAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

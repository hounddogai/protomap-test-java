package com.acme.finance.leasing.paymentschedule.policy;

/** Where a payment schedule policy is in its life cycle. */
public enum PaymentSchedulePolicyStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PaymentSchedulePolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

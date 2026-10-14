package com.acme.finance.leasing.paymentschedule.request;

/** Where a payment schedule budget is in its life cycle. */
public enum PaymentScheduleBudgetStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PaymentScheduleBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

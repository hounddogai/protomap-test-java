package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** Where a payment schedule cycle is in its life cycle. */
public enum PaymentScheduleCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PaymentScheduleCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

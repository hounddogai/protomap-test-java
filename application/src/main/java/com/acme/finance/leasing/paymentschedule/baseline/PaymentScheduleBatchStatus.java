package com.acme.finance.leasing.paymentschedule.baseline;

/** Where a payment schedule batch is in its life cycle. */
public enum PaymentScheduleBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PaymentScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

package com.acme.finance.leasing.paymentschedule.checkpoint;

/** Where a payment schedule override is in its life cycle. */
public enum PaymentScheduleOverrideStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PaymentScheduleOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

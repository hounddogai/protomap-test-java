package com.acme.finance.leasing.paymentschedule.score;

/** Where a payment schedule entry is in its life cycle. */
public enum PaymentScheduleEntryStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PaymentScheduleEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

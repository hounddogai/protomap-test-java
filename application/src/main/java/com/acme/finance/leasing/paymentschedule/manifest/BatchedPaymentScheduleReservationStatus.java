package com.acme.finance.leasing.paymentschedule.manifest;

/** Where a batched payment schedule reservation is in its life cycle. */
public enum BatchedPaymentScheduleReservationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedPaymentScheduleReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

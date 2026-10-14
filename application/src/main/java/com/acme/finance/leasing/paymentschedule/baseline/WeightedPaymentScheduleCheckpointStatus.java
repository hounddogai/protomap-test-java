package com.acme.finance.leasing.paymentschedule.baseline;

/** Where a weighted payment schedule checkpoint is in its life cycle. */
public enum WeightedPaymentScheduleCheckpointStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPaymentScheduleCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

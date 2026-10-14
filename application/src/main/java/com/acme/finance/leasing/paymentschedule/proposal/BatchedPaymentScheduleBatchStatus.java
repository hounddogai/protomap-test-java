package com.acme.finance.leasing.paymentschedule.proposal;

/** Where a batched payment schedule batch is in its life cycle. */
public enum BatchedPaymentScheduleBatchStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BatchedPaymentScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

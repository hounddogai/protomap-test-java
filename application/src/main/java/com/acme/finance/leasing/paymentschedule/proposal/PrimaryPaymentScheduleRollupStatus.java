package com.acme.finance.leasing.paymentschedule.proposal;

/** Where a primary payment schedule rollup is in its life cycle. */
public enum PrimaryPaymentScheduleRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryPaymentScheduleRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

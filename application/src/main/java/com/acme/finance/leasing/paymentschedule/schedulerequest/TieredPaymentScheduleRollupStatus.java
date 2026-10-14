package com.acme.finance.leasing.paymentschedule.schedulerequest;

/** Where a tiered payment schedule rollup is in its life cycle. */
public enum TieredPaymentScheduleRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredPaymentScheduleRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

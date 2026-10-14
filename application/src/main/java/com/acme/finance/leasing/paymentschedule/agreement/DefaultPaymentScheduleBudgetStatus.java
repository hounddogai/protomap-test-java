package com.acme.finance.leasing.paymentschedule.agreement;

/** Where a default payment schedule budget is in its life cycle. */
public enum DefaultPaymentScheduleBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultPaymentScheduleBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

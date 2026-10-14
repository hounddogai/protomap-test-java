package com.acme.finance.revrec.billing.metric;

/** Where a lenient billing metric is in its life cycle. */
public enum LenientBillingMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientBillingMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

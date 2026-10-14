package com.acme.finance.leasing.renewal.variance;

/** Where a lenient renewal variance is in its life cycle. */
public enum LenientRenewalVarianceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientRenewalVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

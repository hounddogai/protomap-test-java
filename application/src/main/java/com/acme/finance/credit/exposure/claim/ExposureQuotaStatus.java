package com.acme.finance.credit.exposure.claim;

/** Where a exposure quota is in its life cycle. */
public enum ExposureQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ExposureQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

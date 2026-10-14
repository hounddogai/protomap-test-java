package com.acme.finance.credit.exposure.entry;

/** Where a tiered exposure quota is in its life cycle. */
public enum TieredExposureQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredExposureQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

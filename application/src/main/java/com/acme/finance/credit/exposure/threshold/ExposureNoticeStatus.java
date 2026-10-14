package com.acme.finance.credit.exposure.threshold;

/** Where a exposure notice is in its life cycle. */
public enum ExposureNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ExposureNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

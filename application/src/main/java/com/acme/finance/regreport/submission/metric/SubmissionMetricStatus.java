package com.acme.finance.regreport.submission.metric;

/** Where a submission metric is in its life cycle. */
public enum SubmissionMetricStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    SubmissionMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}

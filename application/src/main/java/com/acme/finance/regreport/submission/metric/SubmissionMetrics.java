package com.acme.finance.regreport.submission.metric;

public final class SubmissionMetrics {
    private SubmissionMetrics() {}

    /** Starts a submission metric in status new. */
    public static SubmissionMetric newSubmissionMetric(String code, String label) {
        return new SubmissionMetric(code, label, "", "", 0, SubmissionMetricStatus.NEW);
    }
}

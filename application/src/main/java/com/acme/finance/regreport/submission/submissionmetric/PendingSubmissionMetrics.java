package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;

public final class PendingSubmissionMetrics {
    private PendingSubmissionMetrics() {}

    /** Starts a pending submission metric in status planned. */
    public static PendingSubmissionMetric newPendingSubmissionMetric(String code, String label) {
        return new PendingSubmissionMetric(
                code,
                label,
                0,
                0,
                new ArrayList<>(),
                0.0,
                "",
                PendingSubmissionMetricStatus.PLANNED);
    }
}

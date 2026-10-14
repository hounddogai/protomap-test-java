package com.acme.finance.investor.commitment.threshold;

public final class ScheduledCommitmentMetrics {
    private ScheduledCommitmentMetrics() {}

    /** Starts a scheduled commitment metric in status proposed. */
    public static ScheduledCommitmentMetric newScheduledCommitmentMetric(String code, String title) {
        return new ScheduledCommitmentMetric(
                code,
                title,
                "",
                "",
                "",
                false,
                0,
                "",
                ScheduledCommitmentMetricStatus.PROPOSED);
    }
}

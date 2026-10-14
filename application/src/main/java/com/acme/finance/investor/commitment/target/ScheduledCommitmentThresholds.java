package com.acme.finance.investor.commitment.target;

public final class ScheduledCommitmentThresholds {
    private ScheduledCommitmentThresholds() {}

    /** Starts a scheduled commitment threshold in status created. */
    public static ScheduledCommitmentThreshold newScheduledCommitmentThreshold(String code, String label) {
        return new ScheduledCommitmentThreshold(
                code,
                label,
                0,
                0,
                0,
                "",
                "",
                ScheduledCommitmentThresholdStatus.CREATED);
    }
}

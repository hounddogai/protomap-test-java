package com.acme.finance.investor.commitment.threshold;

public final class DefaultCommitmentThresholds {
    private DefaultCommitmentThresholds() {}

    /** Starts a default commitment threshold in status new. */
    public static DefaultCommitmentThreshold newDefaultCommitmentThreshold(String code, String title) {
        return new DefaultCommitmentThreshold(code, title, 0, false, "", DefaultCommitmentThresholdStatus.NEW);
    }
}

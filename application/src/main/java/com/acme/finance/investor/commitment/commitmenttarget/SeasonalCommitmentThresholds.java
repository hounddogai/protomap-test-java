package com.acme.finance.investor.commitment.commitmenttarget;

public final class SeasonalCommitmentThresholds {
    private SeasonalCommitmentThresholds() {}

    /** Starts a seasonal commitment threshold in status idle. */
    public static SeasonalCommitmentThreshold newSeasonalCommitmentThreshold(String code, String title) {
        return new SeasonalCommitmentThreshold(
                code,
                title,
                "",
                0,
                0,
                0.0,
                "",
                "",
                SeasonalCommitmentThresholdStatus.IDLE);
    }
}

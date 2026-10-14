package com.acme.finance.investor.commitment.forecast;

public final class CommitmentForecasts {
    private CommitmentForecasts() {}

    /** Starts a commitment forecast in status idle. */
    public static CommitmentForecast newCommitmentForecast(String code, String label) {
        return new CommitmentForecast(code, label, 0.0, 0, 0.0, CommitmentForecastStatus.IDLE);
    }
}

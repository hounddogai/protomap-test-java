package com.acme.finance.investor.commitment.proposal;

import java.util.HashMap;

public final class DefaultCommitmentForecasts {
    private DefaultCommitmentForecasts() {}

    /** Starts a default commitment forecast in status idle. */
    public static DefaultCommitmentForecast newDefaultCommitmentForecast(String code, String title) {
        return new DefaultCommitmentForecast(
                code,
                title,
                "",
                new HashMap<>(),
                0.0,
                DefaultCommitmentForecastStatus.IDLE);
    }
}

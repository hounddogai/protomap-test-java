package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.ArrayList;

public final class PendingForecastEstimates {
    private PendingForecastEstimates() {}

    /** Starts a pending forecast estimate in status requested. */
    public static PendingForecastEstimate newPendingForecastEstimate(String code, String title) {
        return new PendingForecastEstimate(
                code,
                title,
                "",
                new ArrayList<>(),
                "",
                0,
                0.0,
                0.0,
                "",
                "",
                PendingForecastEstimateStatus.REQUESTED);
    }
}

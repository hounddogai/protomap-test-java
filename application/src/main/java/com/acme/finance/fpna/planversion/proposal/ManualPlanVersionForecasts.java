package com.acme.finance.fpna.planversion.proposal;

public final class ManualPlanVersionForecasts {
    private ManualPlanVersionForecasts() {}

    /** Starts a manual plan version forecast in status requested. */
    public static ManualPlanVersionForecast newManualPlanVersionForecast(String code, String title) {
        return new ManualPlanVersionForecast(
                code,
                title,
                0,
                "",
                "",
                0.0,
                0.0,
                0,
                false,
                ManualPlanVersionForecastStatus.REQUESTED);
    }
}

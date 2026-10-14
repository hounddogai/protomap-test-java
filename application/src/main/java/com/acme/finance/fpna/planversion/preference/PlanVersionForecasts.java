package com.acme.finance.fpna.planversion.preference;

public final class PlanVersionForecasts {
    private PlanVersionForecasts() {}

    /** Starts a plan version forecast in status draft. */
    public static PlanVersionForecast newPlanVersionForecast(String code, String title) {
        return new PlanVersionForecast(code, title, 0.0, 0, 0.0, false, 0, 0, PlanVersionForecastStatus.DRAFT);
    }
}

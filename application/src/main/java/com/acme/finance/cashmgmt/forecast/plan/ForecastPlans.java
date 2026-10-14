package com.acme.finance.cashmgmt.forecast.plan;

public final class ForecastPlans {
    private ForecastPlans() {}

    /** Starts a forecast plan in status draft. */
    public static ForecastPlan newForecastPlan(String code, String label) {
        return new ForecastPlan(code, label, "", 0, "", "", 0, 0, "", "", 0, ForecastPlanStatus.DRAFT);
    }
}

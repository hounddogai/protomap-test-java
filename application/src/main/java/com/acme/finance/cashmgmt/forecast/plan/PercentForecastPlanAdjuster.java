package com.acme.finance.cashmgmt.forecast.plan;

public record PercentForecastPlanAdjuster(double percent) implements ForecastPlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastPlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

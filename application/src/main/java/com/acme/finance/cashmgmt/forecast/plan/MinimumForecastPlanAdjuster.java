package com.acme.finance.cashmgmt.forecast.plan;

public record MinimumForecastPlanAdjuster(double minimum) implements ForecastPlanFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

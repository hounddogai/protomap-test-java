package com.acme.finance.cashmgmt.forecast.plan;

public record CapForecastPlanAdjuster(double cap) implements ForecastPlanFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastPlan item, double value) {
        return Math.min(value, cap);
    }
}

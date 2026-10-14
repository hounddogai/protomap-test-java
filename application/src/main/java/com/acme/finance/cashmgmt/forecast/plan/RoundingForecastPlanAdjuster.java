package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastPlanAdjuster(double step) implements ForecastPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}

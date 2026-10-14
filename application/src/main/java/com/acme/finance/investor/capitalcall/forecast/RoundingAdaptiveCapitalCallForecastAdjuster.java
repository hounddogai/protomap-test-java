package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveCapitalCallForecastAdjuster(double step) implements AdaptiveCapitalCallForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveCapitalCallForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}

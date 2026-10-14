package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastSummaryAdjuster(double step) implements ForecastSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictFilingForecastAdjuster(double step) implements StrictFilingForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictFilingForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}

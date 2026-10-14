package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastDigestAdjuster(double step) implements ForecastDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

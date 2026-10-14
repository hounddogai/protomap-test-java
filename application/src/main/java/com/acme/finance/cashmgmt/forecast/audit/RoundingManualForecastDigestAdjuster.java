package com.acme.finance.cashmgmt.forecast.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualForecastDigestAdjuster(double step) implements ManualForecastDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualForecastDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}

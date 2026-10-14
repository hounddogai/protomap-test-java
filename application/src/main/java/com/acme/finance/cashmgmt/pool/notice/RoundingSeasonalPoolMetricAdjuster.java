package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalPoolMetricAdjuster(double step) implements SeasonalPoolMetricAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalPoolMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}

package com.acme.finance.cashmgmt.pool.notice;

public record MinimumSeasonalPoolMetricAdjuster(double minimum) implements SeasonalPoolMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SeasonalPoolMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

package com.acme.finance.cashmgmt.pool.notice;

import java.util.List;

public record TieredSeasonalPoolMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalPoolMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalPoolMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

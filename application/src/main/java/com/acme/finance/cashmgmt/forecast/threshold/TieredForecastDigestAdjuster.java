package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.List;

public record TieredForecastDigestAdjuster(List<Double> bounds, List<Double> rates) implements ForecastDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ForecastDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

public record TieredRightOfUseForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseForecastStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

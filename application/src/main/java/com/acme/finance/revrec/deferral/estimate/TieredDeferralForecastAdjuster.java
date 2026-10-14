package com.acme.finance.revrec.deferral.estimate;

import java.util.List;

public record TieredDeferralForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DeferralForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

package com.acme.finance.revrec.deferral.baseline;

import java.util.List;

public record TieredRollingDeferralForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingDeferralForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

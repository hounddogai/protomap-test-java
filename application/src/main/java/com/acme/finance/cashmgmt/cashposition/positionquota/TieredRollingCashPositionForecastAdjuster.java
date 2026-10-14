package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;

public record TieredRollingCashPositionForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingCashPositionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingCashPositionForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

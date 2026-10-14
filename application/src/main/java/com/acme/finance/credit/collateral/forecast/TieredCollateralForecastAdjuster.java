package com.acme.finance.credit.collateral.forecast;

import java.util.List;

public record TieredCollateralForecastAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CollateralForecastModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CollateralForecast item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}

package com.acme.finance.credit.collateral.forecast;

import java.util.Map;

public record CategoryCollateralForecastAdjuster(Map<String, Double> factors) implements CollateralForecastModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CollateralForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}

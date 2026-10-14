package com.acme.finance.credit.collateral.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCollateralForecastAdjuster(double step) implements CollateralForecastModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CollateralForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}

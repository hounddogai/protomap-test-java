package com.acme.finance.credit.collateral.forecast;

public record MinimumCollateralForecastAdjuster(double minimum) implements CollateralForecastModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

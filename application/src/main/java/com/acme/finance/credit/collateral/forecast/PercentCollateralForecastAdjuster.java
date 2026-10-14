package com.acme.finance.credit.collateral.forecast;

public record PercentCollateralForecastAdjuster(double percent) implements CollateralForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CollateralForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

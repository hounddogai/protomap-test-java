package com.acme.finance.taxops.taxlot.forecast;

public record PercentFallbackTaxLotForecastAdjuster(double percent) implements FallbackTaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackTaxLotForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

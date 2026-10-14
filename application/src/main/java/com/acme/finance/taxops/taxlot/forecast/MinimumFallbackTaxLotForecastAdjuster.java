package com.acme.finance.taxops.taxlot.forecast;

public record MinimumFallbackTaxLotForecastAdjuster(double minimum) implements FallbackTaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackTaxLotForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}

package com.acme.finance.taxops.taxlot.forecast;

public record CapFallbackTaxLotForecastAdjuster(double cap) implements FallbackTaxLotForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackTaxLotForecast item, double value) {
        return Math.min(value, cap);
    }
}

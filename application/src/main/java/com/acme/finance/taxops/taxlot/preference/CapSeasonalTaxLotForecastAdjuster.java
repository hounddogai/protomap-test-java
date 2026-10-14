package com.acme.finance.taxops.taxlot.preference;

public record CapSeasonalTaxLotForecastAdjuster(double cap) implements SeasonalTaxLotForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalTaxLotForecast item, double value) {
        return Math.min(value, cap);
    }
}

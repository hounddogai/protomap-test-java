package com.acme.finance.taxops.taxlot.preference;

public record PercentSeasonalTaxLotForecastAdjuster(double percent) implements SeasonalTaxLotForecastStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalTaxLotForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

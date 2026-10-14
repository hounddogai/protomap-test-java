package com.acme.finance.regreport.statutoryreturn.digest;

public record PercentStatutoryReturnForecastAdjuster(double percent) implements StatutoryReturnForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

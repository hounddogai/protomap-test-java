package com.acme.finance.closeops.elimination.notice;

public record PercentEliminationForecastAdjuster(double percent) implements EliminationForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

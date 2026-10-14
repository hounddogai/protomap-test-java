package com.acme.finance.fpna.variance.forecast;

public record PercentVarianceForecastAdjuster(double percent) implements VarianceForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

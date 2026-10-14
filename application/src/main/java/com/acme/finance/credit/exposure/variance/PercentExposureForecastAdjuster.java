package com.acme.finance.credit.exposure.variance;

public record PercentExposureForecastAdjuster(double percent) implements ExposureForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ExposureForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

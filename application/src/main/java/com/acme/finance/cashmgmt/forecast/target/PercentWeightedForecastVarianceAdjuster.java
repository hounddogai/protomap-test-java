package com.acme.finance.cashmgmt.forecast.target;

public record PercentWeightedForecastVarianceAdjuster(double percent) implements WeightedForecastVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedForecastVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

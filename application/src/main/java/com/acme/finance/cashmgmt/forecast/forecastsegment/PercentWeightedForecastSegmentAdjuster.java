package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record PercentWeightedForecastSegmentAdjuster(double percent) implements WeightedForecastSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedForecastSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}

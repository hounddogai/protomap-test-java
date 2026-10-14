package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record CapWeightedForecastSegmentAdjuster(double cap) implements WeightedForecastSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedForecastSegment item, double value) {
        return Math.min(value, cap);
    }
}

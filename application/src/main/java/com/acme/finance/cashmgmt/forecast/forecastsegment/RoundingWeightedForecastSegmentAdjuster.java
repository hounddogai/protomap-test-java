package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedForecastSegmentAdjuster(double step) implements WeightedForecastSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedForecastSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}

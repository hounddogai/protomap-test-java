package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.Map;

public record LabelWeightedForecastSegmentAdjuster(
        Map<String, Double> factors) implements WeightedForecastSegmentAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WeightedForecastSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}

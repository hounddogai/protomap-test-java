package com.acme.finance.cashmgmt.forecast.forecastsegment;

public record WeightedForecastSegmentSequenceOffsetAdjuster(double weight) implements WeightedForecastSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(WeightedForecastSegment item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}

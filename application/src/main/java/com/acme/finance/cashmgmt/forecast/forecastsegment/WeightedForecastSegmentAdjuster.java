package com.acme.finance.cashmgmt.forecast.forecastsegment;

/** One step of the weighted forecast segment calculation. */
public interface WeightedForecastSegmentAdjuster {
    String describe();

    double adjust(WeightedForecastSegment item, double value);
}

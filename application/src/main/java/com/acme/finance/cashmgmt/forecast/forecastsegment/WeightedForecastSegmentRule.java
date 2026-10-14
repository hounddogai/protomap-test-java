package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

/** A rule a weighted forecast segment must pass. Check returns its problems, or none. */
public interface WeightedForecastSegmentRule {
    List<String> check(WeightedForecastSegment item);
}

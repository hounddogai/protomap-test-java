package com.acme.finance.cashmgmt.forecast.segment;

import java.util.List;

/** A rule a forecast estimate must pass. Check returns its problems, or none. */
public interface ForecastEstimateRule {
    List<String> check(ForecastEstimate item);
}

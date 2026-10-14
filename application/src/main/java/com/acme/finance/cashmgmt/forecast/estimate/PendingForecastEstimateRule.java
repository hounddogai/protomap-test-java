package com.acme.finance.cashmgmt.forecast.estimate;

import java.util.List;

/** A rule a pending forecast estimate must pass. Check returns its problems, or none. */
public interface PendingForecastEstimateRule {
    List<String> check(PendingForecastEstimate item);
}

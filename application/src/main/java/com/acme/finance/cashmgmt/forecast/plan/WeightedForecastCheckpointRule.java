package com.acme.finance.cashmgmt.forecast.plan;

import java.util.List;

/** A rule a weighted forecast checkpoint must pass. Check returns its problems, or none. */
public interface WeightedForecastCheckpointRule {
    List<String> check(WeightedForecastCheckpoint item);
}

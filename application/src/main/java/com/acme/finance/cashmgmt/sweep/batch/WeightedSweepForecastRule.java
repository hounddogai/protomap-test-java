package com.acme.finance.cashmgmt.sweep.batch;

import java.util.List;

/** A rule a weighted sweep forecast must pass. Check returns its problems, or none. */
public interface WeightedSweepForecastRule {
    List<String> check(WeightedSweepForecast item);
}

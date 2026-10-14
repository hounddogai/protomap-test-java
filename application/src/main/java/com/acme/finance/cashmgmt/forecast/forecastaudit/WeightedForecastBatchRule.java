package com.acme.finance.cashmgmt.forecast.forecastaudit;

import java.util.List;

/** A rule a weighted forecast batch must pass. Check returns its problems, or none. */
public interface WeightedForecastBatchRule {
    List<String> check(WeightedForecastBatch item);
}

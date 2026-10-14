package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;

/** A rule a forecast batch must pass. Check returns its problems, or none. */
public interface ForecastBatchRule {
    List<String> check(ForecastBatch item);
}

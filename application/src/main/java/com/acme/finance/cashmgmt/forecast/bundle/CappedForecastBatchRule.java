package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

/** A rule a capped forecast batch must pass. Check returns its problems, or none. */
public interface CappedForecastBatchRule {
    List<String> check(CappedForecastBatch item);
}

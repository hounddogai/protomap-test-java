package com.acme.finance.cashmgmt.forecast.budget;

import java.util.List;

/** A rule a batched forecast exception must pass. Check returns its problems, or none. */
public interface BatchedForecastExceptionRule {
    List<String> check(BatchedForecastException item);
}

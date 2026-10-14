package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;

/** A rule a forecast summary must pass. Check returns its problems, or none. */
public interface ForecastSummaryRule {
    List<String> check(ForecastSummary item);
}

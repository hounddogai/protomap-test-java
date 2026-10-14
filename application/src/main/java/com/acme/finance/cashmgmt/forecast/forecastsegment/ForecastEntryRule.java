package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;

/** A rule a forecast entry must pass. Check returns its problems, or none. */
public interface ForecastEntryRule {
    List<String> check(ForecastEntry item);
}

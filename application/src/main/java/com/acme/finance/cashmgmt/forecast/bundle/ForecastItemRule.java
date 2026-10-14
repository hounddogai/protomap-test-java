package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

/** A rule a forecast item must pass. Check returns its problems, or none. */
public interface ForecastItemRule {
    List<String> check(ForecastItem item);
}

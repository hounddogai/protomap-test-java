package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;

/** A rule a primary forecast item must pass. Check returns its problems, or none. */
public interface PrimaryForecastItemRule {
    List<String> check(PrimaryForecastItem item);
}

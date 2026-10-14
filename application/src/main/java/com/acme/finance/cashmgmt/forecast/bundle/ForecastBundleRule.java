package com.acme.finance.cashmgmt.forecast.bundle;

import java.util.List;

/** A rule a forecast bundle must pass. Check returns its problems, or none. */
public interface ForecastBundleRule {
    List<String> check(ForecastBundle item);
}

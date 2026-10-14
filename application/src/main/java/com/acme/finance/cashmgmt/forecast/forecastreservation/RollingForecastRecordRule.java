package com.acme.finance.cashmgmt.forecast.forecastreservation;

import java.util.List;

/** A rule a rolling forecast record must pass. Check returns its problems, or none. */
public interface RollingForecastRecordRule {
    List<String> check(RollingForecastRecord item);
}

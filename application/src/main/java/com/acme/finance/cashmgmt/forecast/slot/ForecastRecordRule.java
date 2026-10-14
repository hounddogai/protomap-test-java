package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;

/** A rule a forecast record must pass. Check returns its problems, or none. */
public interface ForecastRecordRule {
    List<String> check(ForecastRecord item);
}

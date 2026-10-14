package com.acme.finance.cashmgmt.forecast.draft;

import java.util.List;

/** A rule a forecast rollup must pass. Check returns its problems, or none. */
public interface ForecastRollupRule {
    List<String> check(ForecastRollup item);
}

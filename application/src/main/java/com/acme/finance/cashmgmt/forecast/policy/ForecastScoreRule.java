package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;

/** A rule a forecast score must pass. Check returns its problems, or none. */
public interface ForecastScoreRule {
    List<String> check(ForecastScore item);
}

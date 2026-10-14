package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;

/** A rule a forecast variance must pass. Check returns its problems, or none. */
public interface ForecastVarianceRule {
    List<String> check(ForecastVariance item);
}

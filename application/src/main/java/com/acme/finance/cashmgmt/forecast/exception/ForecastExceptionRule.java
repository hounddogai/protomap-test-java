package com.acme.finance.cashmgmt.forecast.exception;

import java.util.List;

/** A rule a forecast exception must pass. Check returns its problems, or none. */
public interface ForecastExceptionRule {
    List<String> check(ForecastException item);
}

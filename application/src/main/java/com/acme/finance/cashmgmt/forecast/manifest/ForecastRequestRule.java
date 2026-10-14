package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;

/** A rule a forecast request must pass. Check returns its problems, or none. */
public interface ForecastRequestRule {
    List<String> check(ForecastRequest item);
}

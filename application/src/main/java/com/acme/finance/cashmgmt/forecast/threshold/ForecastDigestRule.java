package com.acme.finance.cashmgmt.forecast.threshold;

import java.util.List;

/** A rule a forecast digest must pass. Check returns its problems, or none. */
public interface ForecastDigestRule {
    List<String> check(ForecastDigest item);
}

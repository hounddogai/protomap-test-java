package com.acme.finance.cashmgmt.forecast.audit;

import java.util.List;

/** A rule a manual forecast digest must pass. Check returns its problems, or none. */
public interface ManualForecastDigestRule {
    List<String> check(ManualForecastDigest item);
}

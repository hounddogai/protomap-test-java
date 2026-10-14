package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;

/** A rule a forecast policy must pass. Check returns its problems, or none. */
public interface ForecastPolicyRule {
    List<String> check(ForecastPolicy item);
}

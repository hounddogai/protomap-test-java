package com.acme.finance.investor.distribution.policy;

import java.util.List;

/** A rule a regional distribution forecast must pass. Check returns its problems, or none. */
public interface RegionalDistributionForecastRule {
    List<String> check(RegionalDistributionForecast item);
}

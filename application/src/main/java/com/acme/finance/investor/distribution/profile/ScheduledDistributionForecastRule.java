package com.acme.finance.investor.distribution.profile;

import java.util.List;

/** A rule a scheduled distribution forecast must pass. Check returns its problems, or none. */
public interface ScheduledDistributionForecastRule {
    List<String> check(ScheduledDistributionForecast item);
}

package com.acme.finance.investor.distribution.variance;

import java.util.List;

/** A rule a distribution forecast must pass. Check returns its problems, or none. */
public interface DistributionForecastRule {
    List<String> check(DistributionForecast item);
}

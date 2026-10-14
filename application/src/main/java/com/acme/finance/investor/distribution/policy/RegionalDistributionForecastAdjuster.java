package com.acme.finance.investor.distribution.policy;

/** One step of the regional distribution forecast calculation. */
public interface RegionalDistributionForecastAdjuster {
    String describe();

    double adjust(RegionalDistributionForecast item, double value);
}

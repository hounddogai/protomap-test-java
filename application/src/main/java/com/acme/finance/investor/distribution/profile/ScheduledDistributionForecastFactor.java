package com.acme.finance.investor.distribution.profile;

/** One step of the scheduled distribution forecast calculation. */
public interface ScheduledDistributionForecastFactor {
    String describe();

    double adjust(ScheduledDistributionForecast item, double value);
}

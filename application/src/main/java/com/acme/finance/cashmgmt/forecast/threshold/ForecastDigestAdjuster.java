package com.acme.finance.cashmgmt.forecast.threshold;

/** One step of the forecast digest calculation. */
public interface ForecastDigestAdjuster {
    String describe();

    double adjust(ForecastDigest item, double value);
}

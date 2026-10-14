package com.acme.finance.cashmgmt.forecast.audit;

/** One step of the manual forecast digest calculation. */
public interface ManualForecastDigestStep {
    String describe();

    double adjust(ManualForecastDigest item, double value);
}

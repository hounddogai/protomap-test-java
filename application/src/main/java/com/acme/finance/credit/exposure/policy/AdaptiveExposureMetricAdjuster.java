package com.acme.finance.credit.exposure.policy;

/** One step of the adaptive exposure metric calculation. */
public interface AdaptiveExposureMetricAdjuster {
    String describe();

    double adjust(AdaptiveExposureMetric item, double value);
}

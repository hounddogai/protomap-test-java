package com.acme.finance.regreport.statutoryreturn.metric;

/** One step of the statutory return metric calculation. */
public interface StatutoryReturnMetricFactor {
    String describe();

    double adjust(StatutoryReturnMetric item, double value);
}

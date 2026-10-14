package com.acme.finance.credit.covenant.metric;

/** One step of the covenant metric calculation. */
public interface CovenantMetricStep {
    String describe();

    double adjust(CovenantMetric item, double value);
}

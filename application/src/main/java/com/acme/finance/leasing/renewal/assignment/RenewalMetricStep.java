package com.acme.finance.leasing.renewal.assignment;

/** One step of the renewal metric calculation. */
public interface RenewalMetricStep {
    String describe();

    double adjust(RenewalMetric item, double value);
}

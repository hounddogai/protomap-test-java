package com.acme.finance.leasing.lease.plan;

/** One step of the lease metric calculation. */
public interface LeaseMetricStep {
    String describe();

    double adjust(LeaseMetric item, double value);
}

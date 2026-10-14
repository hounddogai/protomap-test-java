package com.acme.finance.revrec.deferral.rollup;

/** One step of the deferral metric calculation. */
public interface DeferralMetricStep {
    String describe();

    double adjust(DeferralMetric item, double value);
}

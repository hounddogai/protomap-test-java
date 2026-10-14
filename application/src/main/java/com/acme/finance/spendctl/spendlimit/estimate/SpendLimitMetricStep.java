package com.acme.finance.spendctl.spendlimit.estimate;

/** One step of the spend limit metric calculation. */
public interface SpendLimitMetricStep {
    String describe();

    double adjust(SpendLimitMetric item, double value);
}

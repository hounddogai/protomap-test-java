package com.acme.finance.spendctl.spendlimit.budget;

/** One step of the global spend limit metric calculation. */
public interface GlobalSpendLimitMetricFactor {
    String describe();

    double adjust(GlobalSpendLimitMetric item, double value);
}

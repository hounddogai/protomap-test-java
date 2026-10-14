package com.acme.finance.spendctl.spendlimit.budget;

/** One step of the scheduled spend limit metric calculation. */
public interface ScheduledSpendLimitMetricFactor {
    String describe();

    double adjust(ScheduledSpendLimitMetric item, double value);
}

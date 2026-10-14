package com.acme.finance.taxops.taxreturn.metric;

/** One step of the global tax return metric calculation. */
public interface GlobalTaxReturnMetricAdjuster {
    String describe();

    double adjust(GlobalTaxReturnMetric item, double value);
}

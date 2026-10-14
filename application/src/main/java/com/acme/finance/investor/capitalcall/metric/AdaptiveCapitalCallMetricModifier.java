package com.acme.finance.investor.capitalcall.metric;

/** One step of the adaptive capital call metric calculation. */
public interface AdaptiveCapitalCallMetricModifier {
    String describe();

    double adjust(AdaptiveCapitalCallMetric item, double value);
}

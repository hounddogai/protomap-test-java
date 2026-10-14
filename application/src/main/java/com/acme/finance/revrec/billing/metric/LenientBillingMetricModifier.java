package com.acme.finance.revrec.billing.metric;

/** One step of the lenient billing metric calculation. */
public interface LenientBillingMetricModifier {
    String describe();

    double adjust(LenientBillingMetric item, double value);
}

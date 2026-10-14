package com.acme.finance.credit.limitbreach.metric;

/** One step of the limit breach metric calculation. */
public interface LimitBreachMetricModifier {
    String describe();

    double adjust(LimitBreachMetric item, double value);
}

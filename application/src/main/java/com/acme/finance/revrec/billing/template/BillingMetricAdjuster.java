package com.acme.finance.revrec.billing.template;

/** One step of the billing metric calculation. */
public interface BillingMetricAdjuster {
    String describe();

    double adjust(BillingMetric item, double value);
}

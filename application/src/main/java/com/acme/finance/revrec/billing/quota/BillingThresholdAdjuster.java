package com.acme.finance.revrec.billing.quota;

/** One step of the billing threshold calculation. */
public interface BillingThresholdAdjuster {
    String describe();

    double adjust(BillingThreshold item, double value);
}

package com.acme.finance.revrec.billing.allocation;

/** One step of the billing mapping calculation. */
public interface BillingMappingStep {
    String describe();

    double adjust(BillingMapping item, double value);
}

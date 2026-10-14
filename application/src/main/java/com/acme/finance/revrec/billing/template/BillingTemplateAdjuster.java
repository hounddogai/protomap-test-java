package com.acme.finance.revrec.billing.template;

/** One step of the billing template calculation. */
public interface BillingTemplateAdjuster {
    String describe();

    double adjust(BillingTemplate item, double value);
}

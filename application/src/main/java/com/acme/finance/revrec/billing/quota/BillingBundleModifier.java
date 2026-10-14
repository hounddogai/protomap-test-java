package com.acme.finance.revrec.billing.quota;

/** One step of the billing bundle calculation. */
public interface BillingBundleModifier {
    String describe();

    double adjust(BillingBundle item, double value);
}

package com.acme.finance.revrec.billing.allocation;

/** One step of the billing profile calculation. */
public interface BillingProfileModifier {
    String describe();

    double adjust(BillingProfile item, double value);
}

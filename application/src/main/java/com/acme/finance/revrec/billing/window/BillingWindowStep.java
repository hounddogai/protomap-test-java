package com.acme.finance.revrec.billing.window;

/** One step of the billing window calculation. */
public interface BillingWindowStep {
    String describe();

    double adjust(BillingWindow item, double value);
}

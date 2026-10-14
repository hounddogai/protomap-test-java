package com.acme.finance.revrec.billing.cycle;

/** One step of the billing cycle calculation. */
public interface BillingCycleStep {
    String describe();

    double adjust(BillingCycle item, double value);
}

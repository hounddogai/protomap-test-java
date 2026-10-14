package com.acme.finance.revrec.billing.cycle;

/** One step of the billing estimate calculation. */
public interface BillingEstimateFactor {
    String describe();

    double adjust(BillingEstimate item, double value);
}

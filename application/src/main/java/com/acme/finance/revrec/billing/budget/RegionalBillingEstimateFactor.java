package com.acme.finance.revrec.billing.budget;

/** One step of the regional billing estimate calculation. */
public interface RegionalBillingEstimateFactor {
    String describe();

    double adjust(RegionalBillingEstimate item, double value);
}

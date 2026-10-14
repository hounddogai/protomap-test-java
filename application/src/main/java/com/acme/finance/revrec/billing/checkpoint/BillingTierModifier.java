package com.acme.finance.revrec.billing.checkpoint;

/** One step of the billing tier calculation. */
public interface BillingTierModifier {
    String describe();

    double adjust(BillingTier item, double value);
}

package com.acme.finance.revrec.billing.notice;

/** One step of the primary billing tier calculation. */
public interface PrimaryBillingTierStep {
    String describe();

    double adjust(PrimaryBillingTier item, double value);
}

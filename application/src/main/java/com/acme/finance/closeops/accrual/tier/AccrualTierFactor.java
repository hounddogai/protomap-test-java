package com.acme.finance.closeops.accrual.tier;

/** One step of the accrual tier calculation. */
public interface AccrualTierFactor {
    String describe();

    double adjust(AccrualTier item, double value);
}

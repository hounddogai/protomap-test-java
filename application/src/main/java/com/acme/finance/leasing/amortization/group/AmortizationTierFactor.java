package com.acme.finance.leasing.amortization.group;

/** One step of the amortization tier calculation. */
public interface AmortizationTierFactor {
    String describe();

    double adjust(AmortizationTier item, double value);
}

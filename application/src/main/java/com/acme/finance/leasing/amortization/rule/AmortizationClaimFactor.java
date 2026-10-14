package com.acme.finance.leasing.amortization.rule;

/** One step of the amortization claim calculation. */
public interface AmortizationClaimFactor {
    String describe();

    double adjust(AmortizationClaim item, double value);
}

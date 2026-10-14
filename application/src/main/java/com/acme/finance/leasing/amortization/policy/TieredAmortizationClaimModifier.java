package com.acme.finance.leasing.amortization.policy;

/** One step of the tiered amortization claim calculation. */
public interface TieredAmortizationClaimModifier {
    String describe();

    double adjust(TieredAmortizationClaim item, double value);
}

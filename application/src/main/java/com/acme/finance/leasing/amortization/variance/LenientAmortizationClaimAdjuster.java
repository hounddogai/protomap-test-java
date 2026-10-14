package com.acme.finance.leasing.amortization.variance;

/** One step of the lenient amortization claim calculation. */
public interface LenientAmortizationClaimAdjuster {
    String describe();

    double adjust(LenientAmortizationClaim item, double value);
}

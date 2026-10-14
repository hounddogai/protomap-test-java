package com.acme.finance.leasing.amortization.policy;

/** One step of the legacy amortization policy calculation. */
public interface LegacyAmortizationPolicyFactor {
    String describe();

    double adjust(LegacyAmortizationPolicy item, double value);
}

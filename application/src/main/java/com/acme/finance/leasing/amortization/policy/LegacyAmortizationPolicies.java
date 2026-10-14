package com.acme.finance.leasing.amortization.policy;

public final class LegacyAmortizationPolicies {
    private LegacyAmortizationPolicies() {}

    /** Starts a legacy amortization policy in status created. */
    public static LegacyAmortizationPolicy newLegacyAmortizationPolicy(String code, String label) {
        return new LegacyAmortizationPolicy(
                code,
                label,
                0.0,
                0.0,
                "",
                "",
                0.0,
                0,
                0,
                LegacyAmortizationPolicyStatus.CREATED);
    }
}

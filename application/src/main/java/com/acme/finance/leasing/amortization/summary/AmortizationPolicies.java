package com.acme.finance.leasing.amortization.summary;

public final class AmortizationPolicies {
    private AmortizationPolicies() {}

    /** Starts a amortization policy in status open. */
    public static AmortizationPolicy newAmortizationPolicy(String code, String name) {
        return new AmortizationPolicy(code, name, false, 0, false, AmortizationPolicyStatus.OPEN);
    }
}

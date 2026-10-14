package com.acme.finance.leasing.amortization.rule;

public final class AmortizationClaims {
    private AmortizationClaims() {}

    /** Starts a amortization claim in status created. */
    public static AmortizationClaim newAmortizationClaim(String code, String label) {
        return new AmortizationClaim(code, label, 0.0, 0, 0.0, "", 0.0, 0.0, 0, 0.0, AmortizationClaimStatus.CREATED);
    }
}

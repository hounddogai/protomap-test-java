package com.acme.finance.leasing.amortization.group;

public final class AmortizationTiers {
    private AmortizationTiers() {}

    /** Starts a amortization tier in status open. */
    public static AmortizationTier newAmortizationTier(String code, String label) {
        return new AmortizationTier(code, label, "", "", 0, 0.0, 0.0, 0, AmortizationTierStatus.OPEN);
    }
}

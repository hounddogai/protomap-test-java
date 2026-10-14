package com.acme.finance.leasing.amortization.baseline;

public final class AmortizationBaselines {
    private AmortizationBaselines() {}

    /** Starts a amortization baseline in status draft. */
    public static AmortizationBaseline newAmortizationBaseline(String code, String label) {
        return new AmortizationBaseline(code, label, "", 0, 0, 0.0, false, "", AmortizationBaselineStatus.DRAFT);
    }
}

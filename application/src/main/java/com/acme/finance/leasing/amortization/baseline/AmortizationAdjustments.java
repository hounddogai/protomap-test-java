package com.acme.finance.leasing.amortization.baseline;

public final class AmortizationAdjustments {
    private AmortizationAdjustments() {}

    /** Starts a amortization adjustment in status requested. */
    public static AmortizationAdjustment newAmortizationAdjustment(String code, String label) {
        return new AmortizationAdjustment(
                code,
                label,
                "",
                false,
                0,
                0.0,
                0.0,
                "",
                0,
                "",
                "",
                AmortizationAdjustmentStatus.REQUESTED);
    }
}

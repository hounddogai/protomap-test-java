package com.acme.finance.leasing.amortization.audit;

public final class LegacyAmortizationAdjustments {
    private LegacyAmortizationAdjustments() {}

    /** Starts a legacy amortization adjustment in status created. */
    public static LegacyAmortizationAdjustment newLegacyAmortizationAdjustment(String code, String label) {
        return new LegacyAmortizationAdjustment(
                code,
                label,
                "",
                "",
                0.0,
                0,
                0.0,
                "",
                LegacyAmortizationAdjustmentStatus.CREATED);
    }
}

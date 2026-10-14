package com.acme.finance.leasing.amortization.amortizationdraft;

public final class AdaptiveAmortizationAdjustments {
    private AdaptiveAmortizationAdjustments() {}

    /** Starts a adaptive amortization adjustment in status new. */
    public static AdaptiveAmortizationAdjustment newAdaptiveAmortizationAdjustment(String code, String title) {
        return new AdaptiveAmortizationAdjustment(
                code,
                title,
                false,
                "",
                0,
                0,
                "",
                0.0,
                0,
                0,
                AdaptiveAmortizationAdjustmentStatus.NEW);
    }
}

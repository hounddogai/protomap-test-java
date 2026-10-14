package com.acme.finance.leasing.amortization.amortizationoverride;

public final class PrimaryAmortizationOverrides {
    private PrimaryAmortizationOverrides() {}

    /** Starts a primary amortization override in status idle. */
    public static PrimaryAmortizationOverride newPrimaryAmortizationOverride(String code, String title) {
        return new PrimaryAmortizationOverride(
                code,
                title,
                0.0,
                "",
                0.0,
                "",
                0,
                0.0,
                "",
                0.0,
                "",
                PrimaryAmortizationOverrideStatus.IDLE);
    }
}

package com.acme.finance.leasing.amortization.template;

public final class GlobalAmortizationOverrides {
    private GlobalAmortizationOverrides() {}

    /** Starts a global amortization override in status draft. */
    public static GlobalAmortizationOverride newGlobalAmortizationOverride(String code, String title) {
        return new GlobalAmortizationOverride(code, title, 0.0, 0.0, 0, GlobalAmortizationOverrideStatus.DRAFT);
    }
}

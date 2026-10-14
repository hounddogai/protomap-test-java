package com.acme.finance.leasing.amortization.amortizationoverride;

public final class ManualAmortizationBundles {
    private ManualAmortizationBundles() {}

    /** Starts a manual amortization bundle in status new. */
    public static ManualAmortizationBundle newManualAmortizationBundle(String code, String title) {
        return new ManualAmortizationBundle(
                code,
                title,
                0,
                "",
                0,
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                ManualAmortizationBundleStatus.NEW);
    }
}

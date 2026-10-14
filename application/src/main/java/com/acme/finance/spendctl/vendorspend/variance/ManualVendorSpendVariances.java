package com.acme.finance.spendctl.vendorspend.variance;

public final class ManualVendorSpendVariances {
    private ManualVendorSpendVariances() {}

    /** Starts a manual vendor spend variance in status new. */
    public static ManualVendorSpendVariance newManualVendorSpendVariance(String code, String title) {
        return new ManualVendorSpendVariance(code, title, 0, 0.0, 0, ManualVendorSpendVarianceStatus.NEW);
    }
}

package com.acme.finance.spendctl.vendorspend.bundle;

public final class GlobalVendorSpendBundles {
    private GlobalVendorSpendBundles() {}

    /** Starts a global vendor spend bundle in status draft. */
    public static GlobalVendorSpendBundle newGlobalVendorSpendBundle(String code, String title) {
        return new GlobalVendorSpendBundle(
                code,
                title,
                0,
                "",
                0.0,
                false,
                0.0,
                0.0,
                "",
                0,
                GlobalVendorSpendBundleStatus.DRAFT);
    }
}

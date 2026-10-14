package com.acme.finance.spendctl.vendorspend.digest;

public final class VendorSpendBundles {
    private VendorSpendBundles() {}

    /** Starts a vendor spend bundle in status proposed. */
    public static VendorSpendBundle newVendorSpendBundle(String code, String name) {
        return new VendorSpendBundle(code, name, 0, 0.0, 0.0, 0, "", 0, VendorSpendBundleStatus.PROPOSED);
    }
}

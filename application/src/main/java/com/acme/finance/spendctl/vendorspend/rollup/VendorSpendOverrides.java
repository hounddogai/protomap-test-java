package com.acme.finance.spendctl.vendorspend.rollup;

public final class VendorSpendOverrides {
    private VendorSpendOverrides() {}

    /** Starts a vendor spend override in status draft. */
    public static VendorSpendOverride newVendorSpendOverride(String code, String name) {
        return new VendorSpendOverride(code, name, 0.0, "", 0, 0.0, "", "", "", 0, 0, VendorSpendOverrideStatus.DRAFT);
    }
}

package com.acme.finance.spendctl.vendorspend.rollup;

public final class VendorSpendRollups {
    private VendorSpendRollups() {}

    /** Starts a vendor spend rollup in status created. */
    public static VendorSpendRollup newVendorSpendRollup(String code, String name) {
        return new VendorSpendRollup(code, name, "", "", 0, "", 0, 0.0, VendorSpendRollupStatus.CREATED);
    }
}

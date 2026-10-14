package com.acme.finance.spendctl.vendorspend.budget;

public final class VendorSpendGroups {
    private VendorSpendGroups() {}

    /** Starts a vendor spend group in status new. */
    public static VendorSpendGroup newVendorSpendGroup(String code, String title) {
        return new VendorSpendGroup(code, title, "", 0, 0, 0.0, VendorSpendGroupStatus.NEW);
    }
}

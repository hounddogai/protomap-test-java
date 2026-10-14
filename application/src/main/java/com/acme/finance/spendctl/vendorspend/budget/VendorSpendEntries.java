package com.acme.finance.spendctl.vendorspend.budget;

public final class VendorSpendEntries {
    private VendorSpendEntries() {}

    /** Starts a vendor spend entry in status requested. */
    public static VendorSpendEntry newVendorSpendEntry(String code, String label) {
        return new VendorSpendEntry(code, label, 0, 0.0, 0, 0, "", 0.0, 0.0, VendorSpendEntryStatus.REQUESTED);
    }
}

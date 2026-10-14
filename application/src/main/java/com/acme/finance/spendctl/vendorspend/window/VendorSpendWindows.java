package com.acme.finance.spendctl.vendorspend.window;

public final class VendorSpendWindows {
    private VendorSpendWindows() {}

    /** Starts a vendor spend window in status idle. */
    public static VendorSpendWindow newVendorSpendWindow(String code, String title) {
        return new VendorSpendWindow(code, title, "", 0, "", 0, "", 0.0, 0.0, "", 0.0, VendorSpendWindowStatus.IDLE);
    }
}

package com.acme.finance.spendctl.vendorspend.adjustment;

public final class VendorSpendAdjustments {
    private VendorSpendAdjustments() {}

    /** Starts a vendor spend adjustment in status draft. */
    public static VendorSpendAdjustment newVendorSpendAdjustment(String code, String title) {
        return new VendorSpendAdjustment(code, title, "", 0, 0.0, 0, 0, VendorSpendAdjustmentStatus.DRAFT);
    }
}

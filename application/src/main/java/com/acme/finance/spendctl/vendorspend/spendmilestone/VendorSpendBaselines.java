package com.acme.finance.spendctl.vendorspend.spendmilestone;

public final class VendorSpendBaselines {
    private VendorSpendBaselines() {}

    /** Starts a vendor spend baseline in status requested. */
    public static VendorSpendBaseline newVendorSpendBaseline(String code, String label) {
        return new VendorSpendBaseline(
                code,
                label,
                0,
                0.0,
                0.0,
                0,
                "",
                0,
                0,
                "",
                0.0,
                VendorSpendBaselineStatus.REQUESTED);
    }
}

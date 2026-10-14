package com.acme.finance.spendctl.vendorspend.plan;

public final class LenientVendorSpendBaselines {
    private LenientVendorSpendBaselines() {}

    /** Starts a lenient vendor spend baseline in status created. */
    public static LenientVendorSpendBaseline newLenientVendorSpendBaseline(String code, String label) {
        return new LenientVendorSpendBaseline(
                code,
                label,
                "",
                false,
                0.0,
                "",
                0,
                "",
                0,
                "",
                "",
                LenientVendorSpendBaselineStatus.CREATED);
    }
}

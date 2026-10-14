package com.acme.finance.spendctl.vendorspend.review;

public final class VendorSpendCycles {
    private VendorSpendCycles() {}

    /** Starts a vendor spend cycle in status draft. */
    public static VendorSpendCycle newVendorSpendCycle(String code, String label) {
        return new VendorSpendCycle(
                code,
                label,
                "",
                0.0,
                0.0,
                0,
                0.0,
                false,
                "",
                0.0,
                0.0,
                VendorSpendCycleStatus.DRAFT);
    }
}

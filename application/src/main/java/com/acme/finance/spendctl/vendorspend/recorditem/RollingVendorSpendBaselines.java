package com.acme.finance.spendctl.vendorspend.recorditem;

public final class RollingVendorSpendBaselines {
    private RollingVendorSpendBaselines() {}

    /** Starts a rolling vendor spend baseline in status open. */
    public static RollingVendorSpendBaseline newRollingVendorSpendBaseline(String code, String title) {
        return new RollingVendorSpendBaseline(code, title, 0.0, 0.0, 0, RollingVendorSpendBaselineStatus.OPEN);
    }
}

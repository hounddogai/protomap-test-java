package com.acme.finance.spendctl.vendorspend.reservation;

public final class GlobalVendorSpendThresholds {
    private GlobalVendorSpendThresholds() {}

    /** Starts a global vendor spend threshold in status created. */
    public static GlobalVendorSpendThreshold newGlobalVendorSpendThreshold(String code, String label) {
        return new GlobalVendorSpendThreshold(
                code,
                label,
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                "",
                "",
                GlobalVendorSpendThresholdStatus.CREATED);
    }
}

package com.acme.finance.spendctl.vendorspend.milestone;

public final class TieredVendorSpendThresholds {
    private TieredVendorSpendThresholds() {}

    /** Starts a tiered vendor spend threshold in status idle. */
    public static TieredVendorSpendThreshold newTieredVendorSpendThreshold(String code, String name) {
        return new TieredVendorSpendThreshold(code, name, "", 0, 0.0, 0.0, TieredVendorSpendThresholdStatus.IDLE);
    }
}

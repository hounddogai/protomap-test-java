package com.acme.finance.spendctl.vendorspend.adjustment;

public final class VendorSpendThresholds {
    private VendorSpendThresholds() {}

    /** Starts a vendor spend threshold in status planned. */
    public static VendorSpendThreshold newVendorSpendThreshold(String code, String name) {
        return new VendorSpendThreshold(code, name, 0, false, "", 0, 0, 0, VendorSpendThresholdStatus.PLANNED);
    }
}

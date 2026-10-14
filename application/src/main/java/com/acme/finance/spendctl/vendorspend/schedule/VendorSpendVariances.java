package com.acme.finance.spendctl.vendorspend.schedule;

public final class VendorSpendVariances {
    private VendorSpendVariances() {}

    /** Starts a vendor spend variance in status planned. */
    public static VendorSpendVariance newVendorSpendVariance(String code, String name) {
        return new VendorSpendVariance(code, name, 0, 0.0, 0, "", VendorSpendVarianceStatus.PLANNED);
    }
}

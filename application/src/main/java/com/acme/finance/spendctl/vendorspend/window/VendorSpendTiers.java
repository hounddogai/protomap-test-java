package com.acme.finance.spendctl.vendorspend.window;

public final class VendorSpendTiers {
    private VendorSpendTiers() {}

    /** Starts a vendor spend tier in status open. */
    public static VendorSpendTier newVendorSpendTier(String code, String title) {
        return new VendorSpendTier(code, title, "", "", 0, "", 0, "", VendorSpendTierStatus.OPEN);
    }
}

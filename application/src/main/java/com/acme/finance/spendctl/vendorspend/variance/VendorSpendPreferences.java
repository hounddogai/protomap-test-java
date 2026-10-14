package com.acme.finance.spendctl.vendorspend.variance;

public final class VendorSpendPreferences {
    private VendorSpendPreferences() {}

    /** Starts a vendor spend preference in status idle. */
    public static VendorSpendPreference newVendorSpendPreference(String code, String name) {
        return new VendorSpendPreference(code, name, 0.0, "", 0.0, 0, 0.0, "", "", VendorSpendPreferenceStatus.IDLE);
    }
}

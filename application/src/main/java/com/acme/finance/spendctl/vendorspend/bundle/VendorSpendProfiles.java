package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.HashMap;

public final class VendorSpendProfiles {
    private VendorSpendProfiles() {}

    /** Starts a vendor spend profile in status proposed. */
    public static VendorSpendProfile newVendorSpendProfile(String code, String title) {
        return new VendorSpendProfile(
                code,
                title,
                0.0,
                0,
                0,
                new HashMap<>(),
                "",
                "",
                VendorSpendProfileStatus.PROPOSED);
    }
}

package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.HashMap;

public final class VendorSpendMappings {
    private VendorSpendMappings() {}

    /** Starts a vendor spend mapping in status new. */
    public static VendorSpendMapping newVendorSpendMapping(String code, String name) {
        return new VendorSpendMapping(
                code,
                name,
                new HashMap<>(),
                0,
                "",
                0.0,
                0,
                0,
                "",
                0.0,
                VendorSpendMappingStatus.NEW);
    }
}

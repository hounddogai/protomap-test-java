package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;

public final class VendorSpendPolicies {
    private VendorSpendPolicies() {}

    /** Starts a vendor spend policy in status draft. */
    public static VendorSpendPolicy newVendorSpendPolicy(String code, String title) {
        return new VendorSpendPolicy(
                code,
                title,
                "",
                0,
                new ArrayList<>(),
                false,
                0,
                0.0,
                0,
                VendorSpendPolicyStatus.DRAFT);
    }
}

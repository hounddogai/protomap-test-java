package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.HashMap;

public final class RollingVendorSpendVariances {
    private RollingVendorSpendVariances() {}

    /** Starts a rolling vendor spend variance in status proposed. */
    public static RollingVendorSpendVariance newRollingVendorSpendVariance(String code, String title) {
        return new RollingVendorSpendVariance(
                code,
                title,
                0.0,
                false,
                0,
                "",
                "",
                0.0,
                "",
                0.0,
                new HashMap<>(),
                RollingVendorSpendVarianceStatus.PROPOSED);
    }
}

package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.HashMap;

public final class ManualVendorSpendThresholds {
    private ManualVendorSpendThresholds() {}

    /** Starts a manual vendor spend threshold in status created. */
    public static ManualVendorSpendThreshold newManualVendorSpendThreshold(String code, String name) {
        return new ManualVendorSpendThreshold(
                code,
                name,
                "",
                0,
                0.0,
                "",
                "",
                new HashMap<>(),
                ManualVendorSpendThresholdStatus.CREATED);
    }
}

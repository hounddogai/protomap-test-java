package com.acme.finance.spendctl.vendorspend.bundle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalVendorSpendBundleRules {
    private GlobalVendorSpendBundleRules() {}

    public static GlobalVendorSpendBundleValidator defaultGlobalVendorSpendBundleValidator() {
        return new GlobalVendorSpendBundleValidator(
                new ArrayList<>(List.of(
                        new GlobalVendorSpendBundleTitleLengthRule(3600),
                        new GlobalVendorSpendBundleCostRangeRule(4.5, 3256.9),
                        new GlobalVendorSpendBundleSummaryLengthRule(255),
                        new GlobalVendorSpendBundleActiveGuardRule(80),
                        new GlobalVendorSpendBundleFxRateRangeRule(5.2, 3501.2),
                        new GlobalVendorSpendBundleQuantityRangeRule(120, 255))));
    }
}

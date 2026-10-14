package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public final class ManualVendorSpendVarianceRules {
    private ManualVendorSpendVarianceRules() {}

    public static ManualVendorSpendVarianceValidator defaultManualVendorSpendVarianceValidator() {
        return new ManualVendorSpendVarianceValidator(
                new ArrayList<>(List.of(
                        new ManualVendorSpendVarianceDurationMinutesRangeRule(80, 86400),
                        new ManualVendorSpendVarianceRatioRangeRule(9.9, 3507.8),
                        new ManualVendorSpendVarianceCodePrefixRule("Q"),
                        new ManualVendorSpendVarianceAllowedTitleRule(new ArrayList<>(List.of("global", "pending", "adaptive"))))));
    }
}

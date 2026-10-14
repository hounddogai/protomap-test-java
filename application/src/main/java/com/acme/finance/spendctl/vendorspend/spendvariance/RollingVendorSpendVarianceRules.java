package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.List;

public final class RollingVendorSpendVarianceRules {
    private RollingVendorSpendVarianceRules() {}

    public static RollingVendorSpendVarianceValidator defaultRollingVendorSpendVarianceValidator() {
        return new RollingVendorSpendVarianceValidator(
                new ArrayList<>(List.of(
                        new RollingVendorSpendVarianceCategoryLengthRule(255),
                        new RollingVendorSpendVarianceAllowedCodeRule(new ArrayList<>()),
                        new RollingVendorSpendVarianceRequiredTitleRule("rolling vendor spend variance needs this field"),
                        new RollingVendorSpendVarianceCodePrefixRule("Q"),
                        new RollingVendorSpendVarianceActiveGuardRule(9.5),
                        new RollingVendorSpendVarianceMaximumRangeRule(4.0, 1543.9))));
    }
}

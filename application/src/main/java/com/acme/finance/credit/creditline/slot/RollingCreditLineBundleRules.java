package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public final class RollingCreditLineBundleRules {
    private RollingCreditLineBundleRules() {}

    public static RollingCreditLineBundleValidator defaultRollingCreditLineBundleValidator() {
        return new RollingCreditLineBundleValidator(
                new ArrayList<>(List.of(
                        new RollingCreditLineBundleRequiredCategoryRule("rolling credit line bundle needs this field"),
                        new RollingCreditLineBundleRequiredCostCenterRule("rolling credit line bundle needs an entry"),
                        new RollingCreditLineBundleCategoryLengthRule(86400),
                        new RollingCreditLineBundleAllowedCategoryRule(
                                new ArrayList<>(List.of("legacy", "scheduled", "pending"))))));
    }
}

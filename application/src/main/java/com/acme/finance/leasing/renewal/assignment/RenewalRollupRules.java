package com.acme.finance.leasing.renewal.assignment;

import java.util.ArrayList;
import java.util.List;

public final class RenewalRollupRules {
    private RenewalRollupRules() {}

    public static RenewalRollupValidator defaultRenewalRollupValidator() {
        return new RenewalRollupValidator(
                new ArrayList<>(List.of(
                        new RenewalRollupNameLengthRule(80),
                        new RenewalRollupUpdatedAtRangeRule(32, 120),
                        new RenewalRollupRequiredLocaleRule("renewal rollup needs an entry"),
                        new RenewalRollupRequiredFiscalPeriodRule("renewal rollup needs this field"),
                        new RenewalRollupDiscountRangeRule(0.8, 2984.0),
                        new RenewalRollupCodePrefixRule("Q"))));
    }
}

package com.acme.finance.investor.distribution.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class TieredDistributionBudgetRules {
    private TieredDistributionBudgetRules() {}

    public static TieredDistributionBudgetValidator defaultTieredDistributionBudgetValidator() {
        return new TieredDistributionBudgetValidator(
                new ArrayList<>(List.of(
                        new TieredDistributionBudgetCodePrefixRule("Q"),
                        new TieredDistributionBudgetRequiredNameRule("tiered distribution budget needs a value"),
                        new TieredDistributionBudgetNameLengthRule(16),
                        new TieredDistributionBudgetRequiredCodeRule("tiered distribution budget needs an entry"),
                        new TieredDistributionBudgetUpdatedAtRangeRule(16, 255))));
    }
}

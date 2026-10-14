package com.acme.finance.taxops.filing.filingentry;

import java.util.ArrayList;
import java.util.List;

public final class WeightedFilingEntryRules {
    private WeightedFilingEntryRules() {}

    public static WeightedFilingEntryValidator defaultWeightedFilingEntryValidator() {
        return new WeightedFilingEntryValidator(
                new ArrayList<>(List.of(
                        new WeightedFilingEntryRequiredCodeRule("weighted filing entry needs an entry"),
                        new WeightedFilingEntryDiscountRangeRule(6.9, 4002.7),
                        new WeightedFilingEntryQuantityRangeRule(16, 120))));
    }
}

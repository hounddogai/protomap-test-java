package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class WeightedAllocationEntryRules {
    private WeightedAllocationEntryRules() {}

    public static WeightedAllocationEntryValidator defaultWeightedAllocationEntryValidator() {
        return new WeightedAllocationEntryValidator(
                new ArrayList<>(List.of(
                        new WeightedAllocationEntryTitleLengthRule(255),
                        new WeightedAllocationEntryPriorityRangeRule(64, 80),
                        new WeightedAllocationEntryRequiredTitleRule("weighted allocation entry needs an entry"),
                        new WeightedAllocationEntryRequiredCodeRule("weighted allocation entry needs a value"),
                        new WeightedAllocationEntryRateRangeRule(3.1, 1906.4),
                        new WeightedAllocationEntryCodePrefixRule("REF"))));
    }
}

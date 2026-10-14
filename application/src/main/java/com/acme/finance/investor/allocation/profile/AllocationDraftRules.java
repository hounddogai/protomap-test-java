package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public final class AllocationDraftRules {
    private AllocationDraftRules() {}

    public static AllocationDraftValidator defaultAllocationDraftValidator() {
        return new AllocationDraftValidator(
                new ArrayList<>(List.of(
                        new AllocationDraftFxRateRangeRule(1.7, 1282.7),
                        new AllocationDraftRequiredRegionRule("allocation draft needs a value"),
                        new AllocationDraftTagsLimitRule(3600, new ArrayList<>(List.of("weighted", "adaptive"))),
                        new AllocationDraftLabelLengthRule(80),
                        new AllocationDraftTenorDaysRangeRule(64, 1000))));
    }
}

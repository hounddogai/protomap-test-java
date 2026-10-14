package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBundleRules {
    private AllocationBundleRules() {}

    public static AllocationBundleValidator defaultAllocationBundleValidator() {
        return new AllocationBundleValidator(
                new ArrayList<>(List.of(
                        new AllocationBundleRequiredCodeRule("allocation bundle needs an entry"),
                        new AllocationBundleCodeLengthRule(3600),
                        new AllocationBundleScoreRangeRule(6.4, 3050.8),
                        new AllocationBundleAllowedCodeRule(new ArrayList<>(List.of("scheduled", "legacy", "seasonal"))),
                        new AllocationBundleDescriptionLengthRule(86400),
                        new AllocationBundleRequiredDescriptionRule("allocation bundle needs a value"))));
    }
}

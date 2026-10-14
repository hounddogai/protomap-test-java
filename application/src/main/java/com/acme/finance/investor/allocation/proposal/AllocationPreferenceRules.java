package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public final class AllocationPreferenceRules {
    private AllocationPreferenceRules() {}

    public static AllocationPreferenceValidator defaultAllocationPreferenceValidator() {
        return new AllocationPreferenceValidator(
                new ArrayList<>(List.of(
                        new AllocationPreferenceCategoryLengthRule(1000),
                        new AllocationPreferenceAllowedTitleRule(new ArrayList<>(List.of("adaptive", "weighted", "seasonal"))),
                        new AllocationPreferenceRequiredCodeRule("allocation preference needs a value"),
                        new AllocationPreferenceCodeLengthRule(64))));
    }
}

package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public final class AllocationPreferenceRules {
    private AllocationPreferenceRules() {}

    public static AllocationPreferenceValidator defaultAllocationPreferenceValidator() {
        return new AllocationPreferenceValidator(
                new ArrayList<>(List.of(
                        new AllocationPreferenceNameLengthRule(16),
                        new AllocationPreferenceRequiredNameRule("allocation preference needs an entry"),
                        new AllocationPreferenceVersionRangeRule(255, 1000),
                        new AllocationPreferenceRatioRangeRule(0.6, 3202.6))));
    }
}

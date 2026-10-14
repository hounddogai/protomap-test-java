package com.acme.finance.investor.allocation.allocationvariance;

import java.util.ArrayList;
import java.util.List;

public final class StrictAllocationCycleRules {
    private StrictAllocationCycleRules() {}

    public static StrictAllocationCycleValidator defaultStrictAllocationCycleValidator() {
        return new StrictAllocationCycleValidator(
                new ArrayList<>(List.of(
                        new StrictAllocationCycleEndsAtRangeRule(32, 80),
                        new StrictAllocationCycleAllowedRegionRule(new ArrayList<>(List.of("weighted", "rolling"))),
                        new StrictAllocationCycleRequiredRegionRule("strict allocation cycle needs this field"),
                        new StrictAllocationCycleRequiredLabelRule("strict allocation cycle needs a value"),
                        new StrictAllocationCycleRequiredCodeRule("strict allocation cycle needs a value"),
                        new StrictAllocationCycleLabelLengthRule(32))));
    }
}

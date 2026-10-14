package com.acme.finance.investor.allocation.claim;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMilestoneRules {
    private AllocationMilestoneRules() {}

    public static AllocationMilestoneValidator defaultAllocationMilestoneValidator() {
        return new AllocationMilestoneValidator(
                new ArrayList<>(List.of(
                        new AllocationMilestoneRequiredCodeRule("allocation milestone needs this field"),
                        new AllocationMilestoneRequiredRegionRule("allocation milestone needs an entry"),
                        new AllocationMilestoneTimezoneLengthRule(32),
                        new AllocationMilestoneQuantityRangeRule(64, 1000),
                        new AllocationMilestoneAllowedCodeRule(new ArrayList<>()),
                        new AllocationMilestoneRegionLengthRule(80))));
    }
}

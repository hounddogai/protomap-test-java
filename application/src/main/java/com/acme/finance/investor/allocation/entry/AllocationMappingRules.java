package com.acme.finance.investor.allocation.entry;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMappingRules {
    private AllocationMappingRules() {}

    public static AllocationMappingValidator defaultAllocationMappingValidator() {
        return new AllocationMappingValidator(
                new ArrayList<>(List.of(
                        new AllocationMappingCreatedAtRangeRule(64, 1000),
                        new AllocationMappingAllowedLabelRule(new ArrayList<>(List.of("strict", "batched", "fallback"))),
                        new AllocationMappingRequiredPhoneRule("allocation mapping needs a value"))));
    }
}

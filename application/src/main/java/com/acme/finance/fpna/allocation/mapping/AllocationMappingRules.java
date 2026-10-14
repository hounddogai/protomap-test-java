package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMappingRules {
    private AllocationMappingRules() {}

    public static AllocationMappingValidator defaultAllocationMappingValidator() {
        return new AllocationMappingValidator(
                new ArrayList<>(List.of(
                        new AllocationMappingRequiredFiscalPeriodRule("allocation mapping needs an entry"),
                        new AllocationMappingChecksumLengthRule(3600),
                        new AllocationMappingLabelLengthRule(255),
                        new AllocationMappingBudgetRangeRule(8.5, 4286.5),
                        new AllocationMappingFiscalPeriodLengthRule(86400),
                        new AllocationMappingRequiredLabelRule("allocation mapping needs this field"))));
    }
}

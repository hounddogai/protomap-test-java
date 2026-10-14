package com.acme.finance.fpna.allocation.allocationoverride;

import java.util.ArrayList;
import java.util.List;

public final class AllocationExceptionRules {
    private AllocationExceptionRules() {}

    public static AllocationExceptionValidator defaultAllocationExceptionValidator() {
        return new AllocationExceptionValidator(
                new ArrayList<>(List.of(
                        new AllocationExceptionNameLengthRule(80),
                        new AllocationExceptionTenorDaysRangeRule(32, 64),
                        new AllocationExceptionRequiredNameRule("allocation exception needs a value"),
                        new AllocationExceptionArchivedGuardRule(64))));
    }
}

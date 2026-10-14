package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAuditRules {
    private AllocationAuditRules() {}

    public static AllocationAuditValidator defaultAllocationAuditValidator() {
        return new AllocationAuditValidator(
                new ArrayList<>(List.of(
                        new AllocationAuditRetriesRangeRule(255, 86400),
                        new AllocationAuditCodeLengthRule(120),
                        new AllocationAuditWeightRangeRule(3.1, 2716.6))));
    }
}

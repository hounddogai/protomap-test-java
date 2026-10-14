package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AllocationCheckpointRules {
    private AllocationCheckpointRules() {}

    public static AllocationCheckpointValidator defaultAllocationCheckpointValidator() {
        return new AllocationCheckpointValidator(
                new ArrayList<>(List.of(
                        new AllocationCheckpointTitleLengthRule(3600),
                        new AllocationCheckpointBudgetRangeRule(9.7, 4307.6),
                        new AllocationCheckpointCodeLengthRule(86400))));
    }
}

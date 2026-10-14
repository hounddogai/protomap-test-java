package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public final class AllocationScheduleRules {
    private AllocationScheduleRules() {}

    public static AllocationScheduleValidator defaultAllocationScheduleValidator() {
        return new AllocationScheduleValidator(
                new ArrayList<>(List.of(
                        new AllocationScheduleCounterpartyLengthRule(120),
                        new AllocationScheduleCodeLengthRule(64),
                        new AllocationScheduleBudgetRangeRule(8.8, 2030.8),
                        new AllocationScheduleCeilingRangeRule(1.4, 3921.4),
                        new AllocationScheduleCodePrefixRule("Q"),
                        new AllocationScheduleAllowedCodeRule(new ArrayList<>(List.of("seasonal"))))));
    }
}

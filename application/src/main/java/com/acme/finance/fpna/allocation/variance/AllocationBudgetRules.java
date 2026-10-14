package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBudgetRules {
    private AllocationBudgetRules() {}

    public static AllocationBudgetValidator defaultAllocationBudgetValidator() {
        return new AllocationBudgetValidator(
                new ArrayList<>(List.of(
                        new AllocationBudgetPhoneLengthRule(64),
                        new AllocationBudgetRequiredCodeRule("allocation budget needs an entry"),
                        new AllocationBudgetCodeLengthRule(64),
                        new AllocationBudgetVisibleGuardRule(80),
                        new AllocationBudgetNameLengthRule(120))));
    }
}

package com.acme.finance.fpna.allocation.policy;

import java.util.ArrayList;
import java.util.List;

public final class AllocationBaselineRules {
    private AllocationBaselineRules() {}

    public static AllocationBaselineValidator defaultAllocationBaselineValidator() {
        return new AllocationBaselineValidator(
                new ArrayList<>(List.of(
                        new AllocationBaselineRequiredCodeRule("allocation baseline needs a value"),
                        new AllocationBaselineNameLengthRule(64),
                        new AllocationBaselineCodeLengthRule(32),
                        new AllocationBaselineCostCenterLengthRule(86400))));
    }
}

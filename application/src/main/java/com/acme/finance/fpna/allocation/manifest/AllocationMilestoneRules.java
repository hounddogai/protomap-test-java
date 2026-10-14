package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AllocationMilestoneRules {
    private AllocationMilestoneRules() {}

    public static AllocationMilestoneValidator defaultAllocationMilestoneValidator() {
        return new AllocationMilestoneValidator(
                new ArrayList<>(List.of(
                        new AllocationMilestoneCodeLengthRule(32),
                        new AllocationMilestoneRequiredLedgerCodeRule("allocation milestone needs an entry"),
                        new AllocationMilestoneRequiredCodeRule("allocation milestone needs a value"))));
    }
}

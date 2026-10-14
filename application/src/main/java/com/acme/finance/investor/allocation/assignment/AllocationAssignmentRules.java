package com.acme.finance.investor.allocation.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAssignmentRules {
    private AllocationAssignmentRules() {}

    public static AllocationAssignmentValidator defaultAllocationAssignmentValidator() {
        return new AllocationAssignmentValidator(
                new ArrayList<>(List.of(
                        new AllocationAssignmentApprovalLimitRangeRule(8.1, 2436.4),
                        new AllocationAssignmentCodeLengthRule(16),
                        new AllocationAssignmentGraceDaysRangeRule(80, 255),
                        new AllocationAssignmentRequiredDescriptionRule("allocation assignment needs an entry"))));
    }
}

package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public final class AllocationAssignmentRules {
    private AllocationAssignmentRules() {}

    public static AllocationAssignmentValidator defaultAllocationAssignmentValidator() {
        return new AllocationAssignmentValidator(
                new ArrayList<>(List.of(
                        new AllocationAssignmentExternalRefLengthRule(64),
                        new AllocationAssignmentCodeLengthRule(64),
                        new AllocationAssignmentMaximumRangeRule(0.6, 3587.0),
                        new AllocationAssignmentRequiredLabelRule("allocation assignment needs a value"),
                        new AllocationAssignmentExpiresAtRangeRule(120, 3600))));
    }
}

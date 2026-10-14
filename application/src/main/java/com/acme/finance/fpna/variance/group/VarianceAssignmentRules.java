package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.List;

public final class VarianceAssignmentRules {
    private VarianceAssignmentRules() {}

    public static VarianceAssignmentValidator defaultVarianceAssignmentValidator() {
        return new VarianceAssignmentValidator(
                new ArrayList<>(List.of(
                        new VarianceAssignmentRequiredLedgerCodeRule("variance assignment needs an entry"),
                        new VarianceAssignmentRequiredGlAccountRule("variance assignment needs a value"),
                        new VarianceAssignmentArchivedGuardRule(8.4),
                        new VarianceAssignmentCeilingRangeRule(3.5, 3909.2))));
    }
}

package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionAssignmentRules {
    private PlanVersionAssignmentRules() {}

    public static PlanVersionAssignmentValidator defaultPlanVersionAssignmentValidator() {
        return new PlanVersionAssignmentValidator(
                new ArrayList<>(List.of(
                        new PlanVersionAssignmentAllowedCodeRule(new ArrayList<>(List.of("legacy", "capped"))),
                        new PlanVersionAssignmentDurationMinutesRangeRule(80, 1000),
                        new PlanVersionAssignmentLimitRangeRule(64, 86400),
                        new PlanVersionAssignmentRequiredLabelRule("plan version assignment needs an entry"),
                        new PlanVersionAssignmentCodePrefixRule("ACM"))));
    }
}

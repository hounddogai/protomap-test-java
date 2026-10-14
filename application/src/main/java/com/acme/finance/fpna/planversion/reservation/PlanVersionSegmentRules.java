package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionSegmentRules {
    private PlanVersionSegmentRules() {}

    public static PlanVersionSegmentValidator defaultPlanVersionSegmentValidator() {
        return new PlanVersionSegmentValidator(
                new ArrayList<>(List.of(
                        new PlanVersionSegmentCodeLengthRule(255),
                        new PlanVersionSegmentUnitLengthRule(1000),
                        new PlanVersionSegmentRequiredNameRule("plan version segment needs an entry"))));
    }
}

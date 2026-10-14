package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionScheduleRules {
    private PlanVersionScheduleRules() {}

    public static PlanVersionScheduleValidator defaultPlanVersionScheduleValidator() {
        return new PlanVersionScheduleValidator(
                new ArrayList<>(List.of(
                        new PlanVersionScheduleUpdatedAtRangeRule(1000, 86400),
                        new PlanVersionScheduleMinimumRangeRule(3.9, 230.4),
                        new PlanVersionSchedulePrincipalRangeRule(2.6, 875.0))));
    }
}

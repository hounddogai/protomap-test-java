package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionMilestoneRules {
    private PlanVersionMilestoneRules() {}

    public static PlanVersionMilestoneValidator defaultPlanVersionMilestoneValidator() {
        return new PlanVersionMilestoneValidator(
                new ArrayList<>(List.of(
                        new PlanVersionMilestoneRequiredExternalRefRule("plan version milestone needs an entry"),
                        new PlanVersionMilestoneReviewerLengthRule(1000),
                        new PlanVersionMilestoneRequiredCodeRule("plan version milestone needs this field"),
                        new PlanVersionMilestoneCodeLengthRule(3600))));
    }
}

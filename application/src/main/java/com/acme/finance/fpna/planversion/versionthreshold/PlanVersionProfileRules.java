package com.acme.finance.fpna.planversion.versionthreshold;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionProfileRules {
    private PlanVersionProfileRules() {}

    public static PlanVersionProfileValidator defaultPlanVersionProfileValidator() {
        return new PlanVersionProfileValidator(
                new ArrayList<>(List.of(
                        new PlanVersionProfileCurrencyLengthRule(120),
                        new PlanVersionProfileRequiredCodeRule("plan version profile needs this field"),
                        new PlanVersionProfileAllowedCurrencyRule(new ArrayList<>()))));
    }
}

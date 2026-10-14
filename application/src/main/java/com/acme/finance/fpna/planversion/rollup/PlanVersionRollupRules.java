package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRollupRules {
    private PlanVersionRollupRules() {}

    public static PlanVersionRollupValidator defaultPlanVersionRollupValidator() {
        return new PlanVersionRollupValidator(
                new ArrayList<>(List.of(
                        new PlanVersionRollupCodePrefixRule("Q"),
                        new PlanVersionRollupRequiredSummaryRule("plan version rollup needs this field"),
                        new PlanVersionRollupAllowedCountryRule(new ArrayList<>()),
                        new PlanVersionRollupTitleLengthRule(1000))));
    }
}

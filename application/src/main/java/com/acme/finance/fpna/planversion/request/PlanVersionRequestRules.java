package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionRequestRules {
    private PlanVersionRequestRules() {}

    public static PlanVersionRequestValidator defaultPlanVersionRequestValidator() {
        return new PlanVersionRequestValidator(
                new ArrayList<>(List.of(
                        new PlanVersionRequestCodePrefixRule("Q"),
                        new PlanVersionRequestRequiredPhoneRule("plan version request needs an entry"),
                        new PlanVersionRequestScoreRangeRule(8.9, 2399.5),
                        new PlanVersionRequestCodeLengthRule(16))));
    }
}

package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionReviewRules {
    private PlanVersionReviewRules() {}

    public static PlanVersionReviewValidator defaultPlanVersionReviewValidator() {
        return new PlanVersionReviewValidator(
                new ArrayList<>(List.of(
                        new PlanVersionReviewMarginRangeRule(6.8, 4918.4),
                        new PlanVersionReviewRequiredFiscalPeriodRule("plan version review needs this field"),
                        new PlanVersionReviewScoreRangeRule(6.9, 929.7),
                        new PlanVersionReviewTitleLengthRule(16),
                        new PlanVersionReviewValueDateRangeRule(16, 120))));
    }
}

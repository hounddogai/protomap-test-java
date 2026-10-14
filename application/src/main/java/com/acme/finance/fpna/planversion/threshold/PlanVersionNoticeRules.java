package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionNoticeRules {
    private PlanVersionNoticeRules() {}

    public static PlanVersionNoticeValidator defaultPlanVersionNoticeValidator() {
        return new PlanVersionNoticeValidator(
                new ArrayList<>(List.of(
                        new PlanVersionNoticeAllowedLabelRule(new ArrayList<>()),
                        new PlanVersionNoticeLabelLengthRule(1000),
                        new PlanVersionNoticeRequiredLabelRule("plan version notice needs a value"),
                        new PlanVersionNoticeRequiredCodeRule("plan version notice needs a value"),
                        new PlanVersionNoticeSegmentLengthRule(255))));
    }
}

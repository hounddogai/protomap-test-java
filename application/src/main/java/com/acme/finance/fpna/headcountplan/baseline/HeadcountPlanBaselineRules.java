package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanBaselineRules {
    private HeadcountPlanBaselineRules() {}

    public static HeadcountPlanBaselineValidator defaultHeadcountPlanBaselineValidator() {
        return new HeadcountPlanBaselineValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanBaselineRequiredLabelRule("headcount plan baseline needs an entry"),
                        new HeadcountPlanBaselineAllowedSegmentRule(new ArrayList<>(List.of("batched", "manual", "primary"))),
                        new HeadcountPlanBaselineRequiredCodeRule("headcount plan baseline needs this field"),
                        new HeadcountPlanBaselineStartsAtRangeRule(80, 3600))));
    }
}

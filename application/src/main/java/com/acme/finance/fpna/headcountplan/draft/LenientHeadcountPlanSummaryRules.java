package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public final class LenientHeadcountPlanSummaryRules {
    private LenientHeadcountPlanSummaryRules() {}

    public static LenientHeadcountPlanSummaryValidator defaultLenientHeadcountPlanSummaryValidator() {
        return new LenientHeadcountPlanSummaryValidator(
                new ArrayList<>(List.of(
                        new LenientHeadcountPlanSummaryRequiredCodeRule("lenient headcount plan summary needs a value"),
                        new LenientHeadcountPlanSummaryFloorValueRangeRule(3.9, 3039.8),
                        new LenientHeadcountPlanSummaryCapacityRangeRule(16, 255))));
    }
}

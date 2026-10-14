package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanSummaryRules {
    private FallbackHeadcountPlanSummaryRules() {}

    public static FallbackHeadcountPlanSummaryValidator defaultFallbackHeadcountPlanSummaryValidator() {
        return new FallbackHeadcountPlanSummaryValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanSummarySegmentLengthRule(80),
                        new FallbackHeadcountPlanSummaryLabelLengthRule(255),
                        new FallbackHeadcountPlanSummaryThresholdRangeRule(2.7, 3904.6))));
    }
}

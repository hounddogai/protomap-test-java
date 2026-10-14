package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPlanVersionNoticeRules {
    private LegacyPlanVersionNoticeRules() {}

    public static LegacyPlanVersionNoticeValidator defaultLegacyPlanVersionNoticeValidator() {
        return new LegacyPlanVersionNoticeValidator(
                new ArrayList<>(List.of(
                        new LegacyPlanVersionNoticeAllowedReviewerRule(new ArrayList<>(List.of("manual", "fallback", "tiered"))),
                        new LegacyPlanVersionNoticeRequiredPhoneRule("legacy plan version notice needs a value"),
                        new LegacyPlanVersionNoticeCapacityRangeRule(32, 3600),
                        new LegacyPlanVersionNoticeRatioRangeRule(9.7, 1513.3),
                        new LegacyPlanVersionNoticeRequiredTitleRule("legacy plan version notice needs a value"),
                        new LegacyPlanVersionNoticeRequiredCodeRule("legacy plan version notice needs an entry"))));
    }
}

package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanDraftRules {
    private FallbackHeadcountPlanDraftRules() {}

    public static FallbackHeadcountPlanDraftValidator defaultFallbackHeadcountPlanDraftValidator() {
        return new FallbackHeadcountPlanDraftValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanDraftAttemptsRangeRule(32, 86400),
                        new FallbackHeadcountPlanDraftCodeLengthRule(120),
                        new FallbackHeadcountPlanDraftAllowedCodeRule(new ArrayList<>(List.of("primary"))),
                        new FallbackHeadcountPlanDraftRequiredTitleRule("fallback headcount plan draft needs this field"))));
    }
}

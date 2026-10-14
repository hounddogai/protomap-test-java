package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public final class DefaultHeadcountPlanClaimRules {
    private DefaultHeadcountPlanClaimRules() {}

    public static DefaultHeadcountPlanClaimValidator defaultDefaultHeadcountPlanClaimValidator() {
        return new DefaultHeadcountPlanClaimValidator(
                new ArrayList<>(List.of(
                        new DefaultHeadcountPlanClaimMarginRangeRule(7.3, 2637.3),
                        new DefaultHeadcountPlanClaimAllowedCodeRule(new ArrayList<>(List.of("batched", "weighted", "legacy"))),
                        new DefaultHeadcountPlanClaimRequiredContactEmailRule("default headcount plan claim needs a value"))));
    }
}

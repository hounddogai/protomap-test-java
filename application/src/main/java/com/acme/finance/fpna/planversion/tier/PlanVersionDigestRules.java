package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public final class PlanVersionDigestRules {
    private PlanVersionDigestRules() {}

    public static PlanVersionDigestValidator defaultPlanVersionDigestValidator() {
        return new PlanVersionDigestValidator(
                new ArrayList<>(List.of(
                        new PlanVersionDigestTimezoneLengthRule(64),
                        new PlanVersionDigestGraceDaysRangeRule(32, 64),
                        new PlanVersionDigestTitleLengthRule(255))));
    }
}

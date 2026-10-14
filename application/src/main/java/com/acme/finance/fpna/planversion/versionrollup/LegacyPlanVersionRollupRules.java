package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPlanVersionRollupRules {
    private LegacyPlanVersionRollupRules() {}

    public static LegacyPlanVersionRollupValidator defaultLegacyPlanVersionRollupValidator() {
        return new LegacyPlanVersionRollupValidator(
                new ArrayList<>(List.of(
                        new LegacyPlanVersionRollupChannelLengthRule(64),
                        new LegacyPlanVersionRollupTitleLengthRule(3600),
                        new LegacyPlanVersionRollupRequiredChannelRule("legacy plan version rollup needs this field"),
                        new LegacyPlanVersionRollupRequiredTitleRule("legacy plan version rollup needs this field"),
                        new LegacyPlanVersionRollupAllowedReviewerRule(new ArrayList<>(List.of("rolling", "adaptive"))),
                        new LegacyPlanVersionRollupCostRangeRule(3.8, 2710.4))));
    }
}

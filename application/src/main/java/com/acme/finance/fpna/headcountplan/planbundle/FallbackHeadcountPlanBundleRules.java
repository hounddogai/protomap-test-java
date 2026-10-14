package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackHeadcountPlanBundleRules {
    private FallbackHeadcountPlanBundleRules() {}

    public static FallbackHeadcountPlanBundleValidator defaultFallbackHeadcountPlanBundleValidator() {
        return new FallbackHeadcountPlanBundleValidator(
                new ArrayList<>(List.of(
                        new FallbackHeadcountPlanBundleBatchSizeRangeRule(32, 80),
                        new FallbackHeadcountPlanBundleCodeLengthRule(64),
                        new FallbackHeadcountPlanBundleRequiredChannelRule("fallback headcount plan bundle needs a value"),
                        new FallbackHeadcountPlanBundleCodePrefixRule("Q"),
                        new FallbackHeadcountPlanBundleTagsLimitRule(1000, new ArrayList<>(List.of("scheduled", "adaptive"))))));
    }
}

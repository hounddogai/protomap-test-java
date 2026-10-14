package com.acme.finance.credit.rating.cycle;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingCycleRules {
    private AdaptiveRatingCycleRules() {}

    public static AdaptiveRatingCycleValidator defaultAdaptiveRatingCycleValidator() {
        return new AdaptiveRatingCycleValidator(
                new ArrayList<>(List.of(
                        new AdaptiveRatingCycleRequiredTitleRule("adaptive rating cycle needs this field"),
                        new AdaptiveRatingCycleRequiredCodeRule("adaptive rating cycle needs an entry"),
                        new AdaptiveRatingCycleAllowedTitleRule(new ArrayList<>(List.of("manual"))),
                        new AdaptiveRatingCycleCodePrefixRule("ACM"))));
    }
}

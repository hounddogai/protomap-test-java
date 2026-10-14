package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveRatingRuleEngines {
    private AdaptiveRatingRuleEngines() {}

    public static AdaptiveRatingRuleEngine defaultAdaptiveRatingRuleEngine(Registry flags) {
        return new AdaptiveRatingRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveRatingRuleAdjuster(24.6),
                        new CapAdaptiveRatingRuleAdjuster(40617.0),
                        new FlaggedAdaptiveRatingRuleAdjuster(flags, "adaptive-rating-rule-primary", 5.0))),
                new ArrayList<>(),
                1.8,
                79897.4);
    }
}

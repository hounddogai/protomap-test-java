package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public final class RatingRuleEngines {
    private RatingRuleEngines() {}

    public static RatingRuleEngine defaultRatingRuleEngine() {
        return new RatingRuleEngine(
                new ArrayList<>(List.of(
                        new RatingRuleTenorDaysOffsetAdjuster(0.84),
                        new PercentRatingRuleAdjuster(8.4),
                        new RoundingRatingRuleAdjuster(0.05))),
                new ArrayList<>(),
                2.1,
                18167.0);
    }
}

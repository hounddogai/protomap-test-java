package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingRuleWorkflows {
    private RatingRuleWorkflows() {}

    public static RatingRuleCoordinator newRatingRuleCoordinator(RatingRuleStore store, Clock clock) {
        return new RatingRuleCoordinator(
                store,
                RatingRuleRules.defaultRatingRuleValidator(),
                clock,
                new ArrayList<>(),
                RatingRuleEngines.defaultRatingRuleEngine());
    }
}

package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingThresholdWorkflows {
    private RatingThresholdWorkflows() {}

    public static RatingThresholdManager newRatingThresholdManager(RatingThresholdStore store, Clock clock) {
        return new RatingThresholdManager(
                store,
                RatingThresholdRules.defaultRatingThresholdValidator(),
                clock,
                new ArrayList<>(),
                RatingThresholdEngines.defaultRatingThresholdEngine());
    }
}

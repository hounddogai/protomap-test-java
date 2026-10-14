package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveRatingPlanWorkflows {
    private AdaptiveRatingPlanWorkflows() {}

    public static AdaptiveRatingPlanManager newAdaptiveRatingPlanManager(AdaptiveRatingPlanStore store, Clock clock) {
        return new AdaptiveRatingPlanManager(
                store,
                AdaptiveRatingPlanRules.defaultAdaptiveRatingPlanValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveRatingPlanEngines.defaultAdaptiveRatingPlanEngine());
    }
}

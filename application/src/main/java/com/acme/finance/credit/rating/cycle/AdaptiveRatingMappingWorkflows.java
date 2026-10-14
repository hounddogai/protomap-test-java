package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveRatingMappingWorkflows {
    private AdaptiveRatingMappingWorkflows() {}

    public static AdaptiveRatingMappingManager newAdaptiveRatingMappingManager(AdaptiveRatingMappingStore store, Clock clock) {
        return new AdaptiveRatingMappingManager(
                store,
                AdaptiveRatingMappingRules.defaultAdaptiveRatingMappingValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveRatingMappingEngines.defaultAdaptiveRatingMappingEngine());
    }
}

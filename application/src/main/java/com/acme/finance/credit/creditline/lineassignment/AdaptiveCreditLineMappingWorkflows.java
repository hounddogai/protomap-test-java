package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveCreditLineMappingWorkflows {
    private AdaptiveCreditLineMappingWorkflows() {}

    public static AdaptiveCreditLineMappingDesk newAdaptiveCreditLineMappingDesk(AdaptiveCreditLineMappingStore store, Clock clock) {
        return new AdaptiveCreditLineMappingDesk(
                store,
                AdaptiveCreditLineMappingRules.defaultAdaptiveCreditLineMappingValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveCreditLineMappingEngines.defaultAdaptiveCreditLineMappingEngine());
    }
}

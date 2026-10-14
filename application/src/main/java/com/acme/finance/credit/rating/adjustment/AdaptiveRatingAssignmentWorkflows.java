package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveRatingAssignmentWorkflows {
    private AdaptiveRatingAssignmentWorkflows() {}

    public static AdaptiveRatingAssignmentDesk newAdaptiveRatingAssignmentDesk(AdaptiveRatingAssignmentStore store, Clock clock) {
        return new AdaptiveRatingAssignmentDesk(
                store,
                AdaptiveRatingAssignmentRules.defaultAdaptiveRatingAssignmentValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveRatingAssignmentEngines.defaultAdaptiveRatingAssignmentEngine());
    }
}

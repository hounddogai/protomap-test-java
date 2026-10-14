package com.acme.finance.credit.rating.group;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingGroupWorkflows {
    private RatingGroupWorkflows() {}

    public static RatingGroupCoordinator newRatingGroupCoordinator(RatingGroupStore store, Clock clock) {
        return new RatingGroupCoordinator(
                store,
                RatingGroupRules.defaultRatingGroupValidator(),
                clock,
                new ArrayList<>(),
                RatingGroupEngines.defaultRatingGroupEngine());
    }
}

package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RatingProfileWorkflows {
    private RatingProfileWorkflows() {}

    public static RatingProfileCoordinator newRatingProfileCoordinator(RatingProfileStore store, Clock clock, Registry flags) {
        return new RatingProfileCoordinator(
                store,
                RatingProfileRules.defaultRatingProfileValidator(),
                clock,
                new ArrayList<>(),
                RatingProfileEngines.defaultRatingProfileEngine(flags));
    }
}

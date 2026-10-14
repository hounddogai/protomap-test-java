package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RatingTargetWorkflows {
    private RatingTargetWorkflows() {}

    public static RatingTargetManager newRatingTargetManager(RatingTargetStore store, Clock clock, Registry flags) {
        return new RatingTargetManager(
                store,
                RatingTargetRules.defaultRatingTargetValidator(),
                clock,
                new ArrayList<>(),
                RatingTargetEngines.defaultRatingTargetEngine(flags));
    }
}

package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RatingAssignmentWorkflows {
    private RatingAssignmentWorkflows() {}

    public static RatingAssignmentDesk newRatingAssignmentDesk(RatingAssignmentStore store, Clock clock, Registry flags) {
        return new RatingAssignmentDesk(
                store,
                RatingAssignmentRules.defaultRatingAssignmentValidator(),
                clock,
                new ArrayList<>(),
                RatingAssignmentEngines.defaultRatingAssignmentEngine(flags));
    }
}

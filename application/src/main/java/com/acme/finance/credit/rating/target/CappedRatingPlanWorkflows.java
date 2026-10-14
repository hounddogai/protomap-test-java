package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedRatingPlanWorkflows {
    private CappedRatingPlanWorkflows() {}

    public static CappedRatingPlanCoordinator newCappedRatingPlanCoordinator(CappedRatingPlanStore store, Clock clock) {
        return new CappedRatingPlanCoordinator(
                store,
                CappedRatingPlanRules.defaultCappedRatingPlanValidator(),
                clock,
                new ArrayList<>(),
                CappedRatingPlanEngines.defaultCappedRatingPlanEngine());
    }
}

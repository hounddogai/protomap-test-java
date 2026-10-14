package com.acme.finance.credit.rating.quota;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingBaselineWorkflows {
    private RatingBaselineWorkflows() {}

    public static RatingBaselineWorkflow newRatingBaselineWorkflow(RatingBaselineStore store, Clock clock) {
        return new RatingBaselineWorkflow(
                store,
                RatingBaselineRules.defaultRatingBaselineValidator(),
                clock,
                new ArrayList<>(),
                RatingBaselineEngines.defaultRatingBaselineEngine());
    }
}

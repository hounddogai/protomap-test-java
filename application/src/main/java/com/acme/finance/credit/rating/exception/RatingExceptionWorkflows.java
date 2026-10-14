package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RatingExceptionWorkflows {
    private RatingExceptionWorkflows() {}

    public static RatingExceptionManager newRatingExceptionManager(RatingExceptionStore store, Clock clock) {
        return new RatingExceptionManager(
                store,
                RatingExceptionRules.defaultRatingExceptionValidator(),
                clock,
                new ArrayList<>());
    }
}

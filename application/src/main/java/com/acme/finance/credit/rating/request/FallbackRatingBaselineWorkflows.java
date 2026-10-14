package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class FallbackRatingBaselineWorkflows {
    private FallbackRatingBaselineWorkflows() {}

    public static FallbackRatingBaselineManager newFallbackRatingBaselineManager(FallbackRatingBaselineStore store, Clock clock, Registry flags) {
        return new FallbackRatingBaselineManager(
                store,
                FallbackRatingBaselineRules.defaultFallbackRatingBaselineValidator(),
                clock,
                new ArrayList<>(),
                FallbackRatingBaselineEngines.defaultFallbackRatingBaselineEngine(flags));
    }
}

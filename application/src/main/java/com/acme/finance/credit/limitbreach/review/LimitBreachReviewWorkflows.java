package com.acme.finance.credit.limitbreach.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LimitBreachReviewWorkflows {
    private LimitBreachReviewWorkflows() {}

    public static LimitBreachReviewManager newLimitBreachReviewManager(LimitBreachReviewStore store, Clock clock, Registry flags) {
        return new LimitBreachReviewManager(
                store,
                LimitBreachReviewRules.defaultLimitBreachReviewValidator(),
                clock,
                new ArrayList<>(),
                LimitBreachReviewEngines.defaultLimitBreachReviewEngine(flags));
    }
}

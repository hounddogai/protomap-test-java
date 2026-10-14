package com.acme.finance.spendctl.policybreach.review;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class SeasonalPolicyBreachReviewWorkflows {
    private SeasonalPolicyBreachReviewWorkflows() {}

    public static SeasonalPolicyBreachReviewManager newSeasonalPolicyBreachReviewManager(SeasonalPolicyBreachReviewStore store, Clock clock, Registry flags) {
        return new SeasonalPolicyBreachReviewManager(
                store,
                SeasonalPolicyBreachReviewRules.defaultSeasonalPolicyBreachReviewValidator(),
                clock,
                new ArrayList<>(),
                SeasonalPolicyBreachReviewEngines.defaultSeasonalPolicyBreachReviewEngine(flags));
    }
}

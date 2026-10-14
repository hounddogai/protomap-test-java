package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScheduledTaxReturnReviewWorkflows {
    private ScheduledTaxReturnReviewWorkflows() {}

    public static ScheduledTaxReturnReviewCoordinator newScheduledTaxReturnReviewCoordinator(ScheduledTaxReturnReviewStore store, Clock clock) {
        return new ScheduledTaxReturnReviewCoordinator(
                store,
                ScheduledTaxReturnReviewRules.defaultScheduledTaxReturnReviewValidator(),
                clock,
                new ArrayList<>(),
                ScheduledTaxReturnReviewEngines.defaultScheduledTaxReturnReviewEngine());
    }
}

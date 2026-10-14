package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class CappedRatingOverrideWorkflows {
    private CappedRatingOverrideWorkflows() {}

    public static CappedRatingOverrideCoordinator newCappedRatingOverrideCoordinator(CappedRatingOverrideStore store, Clock clock) {
        return new CappedRatingOverrideCoordinator(
                store,
                CappedRatingOverrideRules.defaultCappedRatingOverrideValidator(),
                clock,
                new ArrayList<>());
    }
}

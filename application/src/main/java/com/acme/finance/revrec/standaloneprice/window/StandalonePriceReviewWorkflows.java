package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StandalonePriceReviewWorkflows {
    private StandalonePriceReviewWorkflows() {}

    public static StandalonePriceReviewCoordinator newStandalonePriceReviewCoordinator(StandalonePriceReviewStore store, Clock clock) {
        return new StandalonePriceReviewCoordinator(
                store,
                StandalonePriceReviewRules.defaultStandalonePriceReviewValidator(),
                clock,
                new ArrayList<>(),
                StandalonePriceReviewEngines.defaultStandalonePriceReviewEngine());
    }
}

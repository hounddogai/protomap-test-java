package com.acme.finance.credit.rating.seasonalratingwindow;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedRatingBatchWorkflows {
    private WeightedRatingBatchWorkflows() {}

    public static WeightedRatingBatchCoordinator newWeightedRatingBatchCoordinator(WeightedRatingBatchStore store, Clock clock) {
        return new WeightedRatingBatchCoordinator(
                store,
                WeightedRatingBatchRules.defaultWeightedRatingBatchValidator(),
                clock,
                new ArrayList<>(),
                WeightedRatingBatchEngines.defaultWeightedRatingBatchEngine());
    }
}

package com.acme.finance.cashmgmt.cashposition.segment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedCashPositionSegmentWorkflows {
    private WeightedCashPositionSegmentWorkflows() {}

    public static WeightedCashPositionSegmentService newWeightedCashPositionSegmentService(WeightedCashPositionSegmentStore store, Clock clock) {
        return new WeightedCashPositionSegmentService(
                store,
                WeightedCashPositionSegmentRules.defaultWeightedCashPositionSegmentValidator(),
                clock,
                new ArrayList<>(),
                WeightedCashPositionSegmentEngines.defaultWeightedCashPositionSegmentEngine());
    }
}

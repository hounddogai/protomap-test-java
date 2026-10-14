package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedRatingPlanEngines {
    private CappedRatingPlanEngines() {}

    public static CappedRatingPlanEngine defaultCappedRatingPlanEngine() {
        return new CappedRatingPlanEngine(
                new ArrayList<>(List.of(
                        new LabelCappedRatingPlanAdjuster(new HashMap<>(Map.of("west", 0.75))),
                        new PercentCappedRatingPlanAdjuster(4.0),
                        new TieredCappedRatingPlanAdjuster(
                                new ArrayList<>(List.of(498.0, 3081.0, 3225.0)),
                                new ArrayList<>(List.of(1.11, 1.15, 1.03))),
                        new MinimumCappedRatingPlanAdjuster(9.3),
                        new CapCappedRatingPlanAdjuster(17521.0),
                        new CappedRatingPlanQuantityOffsetAdjuster(0.59))),
                new ArrayList<>(),
                3.0,
                95402.6);
    }
}

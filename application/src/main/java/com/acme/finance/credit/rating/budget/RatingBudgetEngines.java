package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingBudgetEngines {
    private RatingBudgetEngines() {}

    public static RatingBudgetEngine defaultRatingBudgetEngine() {
        return new RatingBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredRatingBudgetAdjuster(
                                new ArrayList<>(List.of(2226.0, 8705.0)),
                                new ArrayList<>(List.of(1.18, 1.0))),
                        new RoundingRatingBudgetAdjuster(0.5),
                        new CapRatingBudgetAdjuster(33256.0),
                        new PercentRatingBudgetAdjuster(-21.5),
                        new RegionRatingBudgetAdjuster(new HashMap<>(Map.of("east", 1.28))))),
                new ArrayList<>(),
                2.9,
                72020.9);
    }
}

package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StandalonePriceReviewEngines {
    private StandalonePriceReviewEngines() {}

    public static StandalonePriceReviewEngine defaultStandalonePriceReviewEngine() {
        return new StandalonePriceReviewEngine(
                new ArrayList<>(List.of(
                        new RegionStandalonePriceReviewAdjuster(
                                new HashMap<>(Map.of("central", 1.18, "retail", 1.24, "north", 0.74))),
                        new MinimumStandalonePriceReviewAdjuster(42.3),
                        new RoundingStandalonePriceReviewAdjuster(0.05),
                        new PercentStandalonePriceReviewAdjuster(-15.5),
                        new CapStandalonePriceReviewAdjuster(15832.0))),
                new ArrayList<>(),
                1.0,
                17837.1);
    }
}

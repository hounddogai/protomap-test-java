package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalPurchaseCardReviewEngines {
    private SeasonalPurchaseCardReviewEngines() {}

    public static SeasonalPurchaseCardReviewEngine defaultSeasonalPurchaseCardReviewEngine() {
        return new SeasonalPurchaseCardReviewEngine(
                new ArrayList<>(List.of(
                        new LocaleSeasonalPurchaseCardReviewAdjuster(new HashMap<>(Map.of("south", 0.88))),
                        new PercentSeasonalPurchaseCardReviewAdjuster(-6.3),
                        new MinimumSeasonalPurchaseCardReviewAdjuster(23.6),
                        new RoundingSeasonalPurchaseCardReviewAdjuster(1.0))),
                new ArrayList<>(),
                1.2,
                13932.8);
    }
}

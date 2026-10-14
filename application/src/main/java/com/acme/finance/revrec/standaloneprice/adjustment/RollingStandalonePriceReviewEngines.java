package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RollingStandalonePriceReviewEngines {
    private RollingStandalonePriceReviewEngines() {}

    public static RollingStandalonePriceReviewEngine defaultRollingStandalonePriceReviewEngine(Registry flags) {
        return new RollingStandalonePriceReviewEngine(
                new ArrayList<>(List.of(
                        new MinimumRollingStandalonePriceReviewAdjuster(45.3),
                        new RollingStandalonePriceReviewRateOffsetAdjuster(1.76),
                        new CapRollingStandalonePriceReviewAdjuster(5735.0),
                        new PercentRollingStandalonePriceReviewAdjuster(11.2),
                        new FlaggedRollingStandalonePriceReviewAdjuster(
                                flags,
                                "rolling-standalone-price-review-scheduled",
                                -7.3),
                        new TieredRollingStandalonePriceReviewAdjuster(
                                new ArrayList<>(List.of(3181.0, 7933.0)),
                                new ArrayList<>(List.of(1.11, 1.01))))),
                new ArrayList<>(),
                0.9,
                64617.0);
    }
}

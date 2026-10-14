package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingRollupEngines {
    private RatingRollupEngines() {}

    public static RatingRollupEngine defaultRatingRollupEngine(Registry flags) {
        return new RatingRollupEngine(
                new ArrayList<>(List.of(
                        new TieredRatingRollupAdjuster(
                                new ArrayList<>(List.of(4205.0, 4754.0, 5595.0)),
                                new ArrayList<>(List.of(1.08, 0.83, 1.12))),
                        new FlaggedRatingRollupAdjuster(flags, "rating-rollup-tiered", -2.1),
                        new RatingRollupFloorValueOffsetAdjuster(0.34),
                        new MinimumRatingRollupAdjuster(31.8))),
                new ArrayList<>(),
                3.6,
                77065.8);
    }
}

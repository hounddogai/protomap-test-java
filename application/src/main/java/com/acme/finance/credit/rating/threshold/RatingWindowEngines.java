package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingWindowEngines {
    private RatingWindowEngines() {}

    public static RatingWindowEngine defaultRatingWindowEngine(Registry flags) {
        return new RatingWindowEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingWindowAdjuster(flags, "rating-window-adaptive", -8.0),
                        new TieredRatingWindowAdjuster(
                                new ArrayList<>(List.of(1932.0, 5541.0, 6250.0, 7973.0)),
                                new ArrayList<>(List.of(0.99, 1.12, 1.07, 1.13))),
                        new PercentRatingWindowAdjuster(10.9),
                        new RoundingRatingWindowAdjuster(0.5))),
                new ArrayList<>(),
                4.2,
                13212.1);
    }
}

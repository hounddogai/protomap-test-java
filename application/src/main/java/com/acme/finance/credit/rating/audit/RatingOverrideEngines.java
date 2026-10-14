package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingOverrideEngines {
    private RatingOverrideEngines() {}

    public static RatingOverrideEngine defaultRatingOverrideEngine(Registry flags) {
        return new RatingOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentRatingOverrideAdjuster(-19.0),
                        new CapRatingOverrideAdjuster(49693.0),
                        new TieredRatingOverrideAdjuster(
                                new ArrayList<>(List.of(3752.0, 3927.0, 4611.0)),
                                new ArrayList<>(List.of(1.03, 0.89, 0.9))),
                        new FlaggedRatingOverrideAdjuster(flags, "rating-override-default", 1.6))),
                new ArrayList<>(),
                2.8,
                95875.3);
    }
}

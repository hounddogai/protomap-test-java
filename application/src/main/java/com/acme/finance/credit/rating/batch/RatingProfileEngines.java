package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingProfileEngines {
    private RatingProfileEngines() {}

    public static RatingProfileEngine defaultRatingProfileEngine(Registry flags) {
        return new RatingProfileEngine(
                new ArrayList<>(List.of(
                        new CapRatingProfileAdjuster(43278.0),
                        new TieredRatingProfileAdjuster(
                                new ArrayList<>(List.of(1397.0, 3733.0, 6452.0)),
                                new ArrayList<>(List.of(1.1, 0.97, 0.82))),
                        new FlaggedRatingProfileAdjuster(flags, "rating-profile-pending", 0.1))),
                new ArrayList<>(),
                2.8,
                59458.6);
    }
}

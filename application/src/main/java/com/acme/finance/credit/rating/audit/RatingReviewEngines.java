package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingReviewEngines {
    private RatingReviewEngines() {}

    public static RatingReviewEngine defaultRatingReviewEngine(Registry flags) {
        return new RatingReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingReviewAdjuster(flags, "rating-review-tiered", 7.9),
                        new PercentRatingReviewAdjuster(-16.7),
                        new TieredRatingReviewAdjuster(
                                new ArrayList<>(List.of(4176.0, 6197.0)),
                                new ArrayList<>(List.of(0.92, 1.15))))),
                new ArrayList<>(),
                1.6,
                65146.0);
    }
}

package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RatingDraftEngines {
    private RatingDraftEngines() {}

    public static RatingDraftEngine defaultRatingDraftEngine(Registry flags) {
        return new RatingDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingDraftAdjuster(flags, "rating-draft-regional", 5.4),
                        new PercentRatingDraftAdjuster(2.4),
                        new CapRatingDraftAdjuster(37303.0))),
                new ArrayList<>(),
                2.1,
                69530.2);
    }
}

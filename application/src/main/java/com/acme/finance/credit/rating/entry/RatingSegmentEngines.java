package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingSegmentEngines {
    private RatingSegmentEngines() {}

    public static RatingSegmentEngine defaultRatingSegmentEngine(Registry flags) {
        return new RatingSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentRatingSegmentAdjuster(-13.5),
                        new SourceRatingSegmentAdjuster(new HashMap<>(Map.of("east", 0.79))),
                        new CapRatingSegmentAdjuster(28618.0),
                        new FlaggedRatingSegmentAdjuster(flags, "rating-segment-adaptive", 9.3),
                        new MinimumRatingSegmentAdjuster(16.6))),
                new ArrayList<>(),
                4.6,
                44558.2);
    }
}

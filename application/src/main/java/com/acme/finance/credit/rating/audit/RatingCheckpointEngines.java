package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingCheckpointEngines {
    private RatingCheckpointEngines() {}

    public static RatingCheckpointEngine defaultRatingCheckpointEngine(Registry flags) {
        return new RatingCheckpointEngine(
                new ArrayList<>(List.of(
                        new RoundingRatingCheckpointAdjuster(1.0),
                        new TieredRatingCheckpointAdjuster(
                                new ArrayList<>(List.of(298.0, 7488.0, 9751.0)),
                                new ArrayList<>(List.of(1.08, 1.15, 1.17))),
                        new PercentRatingCheckpointAdjuster(-2.3),
                        new FlaggedRatingCheckpointAdjuster(flags, "rating-checkpoint-rolling", 8.7),
                        new NameRatingCheckpointAdjuster(new HashMap<>(Map.of("west", 0.92))),
                        new CapRatingCheckpointAdjuster(2415.0))),
                new ArrayList<>(),
                2.4,
                47502.0);
    }
}

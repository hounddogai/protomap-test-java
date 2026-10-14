package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingSnapshotEngines {
    private RatingSnapshotEngines() {}

    public static RatingSnapshotEngine defaultRatingSnapshotEngine(Registry flags) {
        return new RatingSnapshotEngine(
                new ArrayList<>(List.of(
                        new RatingSnapshotThresholdOffsetAdjuster(0.7),
                        new CapRatingSnapshotAdjuster(14638.0),
                        new RoundingRatingSnapshotAdjuster(1.0),
                        new PercentRatingSnapshotAdjuster(-8.9),
                        new FlaggedRatingSnapshotAdjuster(flags, "rating-snapshot-regional", -0.9),
                        new NameRatingSnapshotAdjuster(new HashMap<>(Map.of("north", 0.87, "retail", 1.15, "online", 0.93))))),
                new ArrayList<>(),
                0.9,
                5047.5);
    }
}

package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingRecordEngines {
    private RatingRecordEngines() {}

    public static RatingRecordEngine defaultRatingRecordEngine(Registry flags) {
        return new RatingRecordEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingRecordAdjuster(flags, "rating-record-strict", 9.8),
                        new PercentRatingRecordAdjuster(1.5),
                        new TieredRatingRecordAdjuster(
                                new ArrayList<>(List.of(5829.0, 8960.0, 9093.0)),
                                new ArrayList<>(List.of(0.94, 0.97, 1.02))),
                        new CountryRatingRecordAdjuster(new HashMap<>(Map.of("north", 1.03, "online", 0.8, "south", 0.71))))),
                new ArrayList<>(),
                4.0,
                69814.0);
    }
}

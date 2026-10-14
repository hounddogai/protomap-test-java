package com.acme.finance.credit.rating.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingEntryEngines {
    private RatingEntryEngines() {}

    public static RatingEntryEngine defaultRatingEntryEngine(Registry flags) {
        return new RatingEntryEngine(
                new ArrayList<>(List.of(
                        new FlaggedRatingEntryAdjuster(flags, "rating-entry-global", -6.1),
                        new MinimumRatingEntryAdjuster(13.3),
                        new TieredRatingEntryAdjuster(
                                new ArrayList<>(List.of(2910.0, 4160.0, 4995.0)),
                                new ArrayList<>(List.of(1.0, 1.18, 0.86))),
                        new CapRatingEntryAdjuster(16168.0),
                        new RatingEntrySequenceOffsetAdjuster(0.77),
                        new TitleRatingEntryAdjuster(new HashMap<>(Map.of("retail", 1.22, "east", 1.25, "central", 1.24))))),
                new ArrayList<>(),
                4.5,
                43242.7);
    }
}

package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingRatingProfileEngines {
    private PendingRatingProfileEngines() {}

    public static PendingRatingProfileEngine defaultPendingRatingProfileEngine() {
        return new PendingRatingProfileEngine(
                new ArrayList<>(List.of(
                        new CapPendingRatingProfileAdjuster(13907.0),
                        new TieredPendingRatingProfileAdjuster(
                                new ArrayList<>(List.of(2814.0, 3054.0, 3250.0)),
                                new ArrayList<>(List.of(1.1, 0.92, 1.02))),
                        new SourcePendingRatingProfileAdjuster(new HashMap<>(Map.of("south", 1.22, "online", 1.16))),
                        new MinimumPendingRatingProfileAdjuster(49.5))),
                new ArrayList<>(),
                0.1,
                53228.0);
    }
}

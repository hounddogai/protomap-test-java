package com.acme.finance.credit.rating.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryRatingWindowEngines {
    private PrimaryRatingWindowEngines() {}

    public static PrimaryRatingWindowEngine defaultPrimaryRatingWindowEngine() {
        return new PrimaryRatingWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimaryRatingWindowAdjuster(48.1),
                        new LocalePrimaryRatingWindowAdjuster(new HashMap<>(Map.of("south", 1.26))),
                        new TieredPrimaryRatingWindowAdjuster(
                                new ArrayList<>(List.of(1439.0, 3878.0, 7482.0)),
                                new ArrayList<>(List.of(1.14, 1.0, 1.06))),
                        new PercentPrimaryRatingWindowAdjuster(-11.3),
                        new CapPrimaryRatingWindowAdjuster(19790.0),
                        new PrimaryRatingWindowQuantityOffsetAdjuster(0.95))),
                new ArrayList<>(),
                1.3,
                3186.0);
    }
}

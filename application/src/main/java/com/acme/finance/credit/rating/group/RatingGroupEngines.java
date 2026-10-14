package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RatingGroupEngines {
    private RatingGroupEngines() {}

    public static RatingGroupEngine defaultRatingGroupEngine() {
        return new RatingGroupEngine(
                new ArrayList<>(List.of(
                        new RatingGroupFloorValueOffsetAdjuster(0.56),
                        new UnitRatingGroupAdjuster(new HashMap<>(Map.of("east", 1.11, "central", 1.14))),
                        new MinimumRatingGroupAdjuster(48.7))),
                new ArrayList<>(),
                0.2,
                27365.5);
    }
}

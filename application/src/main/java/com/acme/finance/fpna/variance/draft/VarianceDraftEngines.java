package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceDraftEngines {
    private VarianceDraftEngines() {}

    public static VarianceDraftEngine defaultVarianceDraftEngine() {
        return new VarianceDraftEngine(
                new ArrayList<>(List.of(
                        new VarianceDraftInterestRateOffsetAdjuster(0.1),
                        new PercentVarianceDraftAdjuster(20.1),
                        new NameVarianceDraftAdjuster(new HashMap<>(Map.of("east", 1.26, "online", 0.82, "south", 1.34))),
                        new TieredVarianceDraftAdjuster(
                                new ArrayList<>(List.of(1725.0, 3934.0, 8127.0)),
                                new ArrayList<>(List.of(1.17, 0.93, 0.88))))),
                new ArrayList<>(),
                1.4,
                59338.3);
    }
}

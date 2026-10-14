package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveCreditLineMappingEngines {
    private AdaptiveCreditLineMappingEngines() {}

    public static AdaptiveCreditLineMappingEngine defaultAdaptiveCreditLineMappingEngine() {
        return new AdaptiveCreditLineMappingEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveCreditLineMappingAdjuster(14.9),
                        new TieredAdaptiveCreditLineMappingAdjuster(
                                new ArrayList<>(List.of(420.0, 737.0, 4211.0)),
                                new ArrayList<>(List.of(0.97, 0.89, 0.95))),
                        new MinimumAdaptiveCreditLineMappingAdjuster(42.9),
                        new CapAdaptiveCreditLineMappingAdjuster(30895.0),
                        new UnitAdaptiveCreditLineMappingAdjuster(new HashMap<>(Map.of("west", 1.08, "north", 1.04))))),
                new ArrayList<>(),
                1.9,
                34484.1);
    }
}

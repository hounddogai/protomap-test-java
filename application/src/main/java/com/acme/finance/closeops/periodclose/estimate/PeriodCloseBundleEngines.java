package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PeriodCloseBundleEngines {
    private PeriodCloseBundleEngines() {}

    public static PeriodCloseBundleEngine defaultPeriodCloseBundleEngine() {
        return new PeriodCloseBundleEngine(
                new ArrayList<>(List.of(
                        new CapPeriodCloseBundleAdjuster(587.0),
                        new TieredPeriodCloseBundleAdjuster(
                                new ArrayList<>(List.of(1149.0, 2891.0, 3043.0, 3236.0)),
                                new ArrayList<>(List.of(1.12, 0.86, 1.07, 1.14))),
                        new RegionPeriodCloseBundleAdjuster(new HashMap<>(Map.of("north", 0.72, "central", 0.83, "west", 1.24))))),
                new ArrayList<>(),
                1.9,
                94711.3);
    }
}

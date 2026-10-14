package com.acme.finance.fpna.variance.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RegionalVarianceAllocationEngines {
    private RegionalVarianceAllocationEngines() {}

    public static RegionalVarianceAllocationEngine defaultRegionalVarianceAllocationEngine() {
        return new RegionalVarianceAllocationEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalVarianceAllocationAdjuster(5.0),
                        new MinimumRegionalVarianceAllocationAdjuster(24.8),
                        new PercentRegionalVarianceAllocationAdjuster(16.6),
                        new RegionRegionalVarianceAllocationAdjuster(
                                new HashMap<>(Map.of("east", 1.04, "retail", 1.15, "west", 1.23))),
                        new RegionalVarianceAllocationRevisionOffsetAdjuster(1.29))),
                new ArrayList<>(),
                2.0,
                98519.1);
    }
}

package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultDistributionOverrideEngines {
    private DefaultDistributionOverrideEngines() {}

    public static DefaultDistributionOverrideEngine defaultDefaultDistributionOverrideEngine() {
        return new DefaultDistributionOverrideEngine(
                new ArrayList<>(List.of(
                        new SegmentDefaultDistributionOverrideAdjuster(
                                new HashMap<>(Map.of("online", 1.15, "south", 0.72, "west", 1.21))),
                        new TieredDefaultDistributionOverrideAdjuster(
                                new ArrayList<>(List.of(2114.0, 5932.0, 7052.0, 9659.0)),
                                new ArrayList<>(List.of(1.13, 1.07, 1.04, 0.86))),
                        new MinimumDefaultDistributionOverrideAdjuster(21.3),
                        new PercentDefaultDistributionOverrideAdjuster(22.8))),
                new ArrayList<>(),
                3.9,
                35551.0);
    }
}

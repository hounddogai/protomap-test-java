package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultFilingThresholdEngines {
    private DefaultFilingThresholdEngines() {}

    public static DefaultFilingThresholdEngine defaultDefaultFilingThresholdEngine() {
        return new DefaultFilingThresholdEngine(
                new ArrayList<>(List.of(
                        new RegionDefaultFilingThresholdAdjuster(new HashMap<>(Map.of("online", 0.76))),
                        new RoundingDefaultFilingThresholdAdjuster(0.05),
                        new TieredDefaultFilingThresholdAdjuster(
                                new ArrayList<>(List.of(3794.0, 4953.0, 5187.0)),
                                new ArrayList<>(List.of(0.85, 1.09, 0.86))),
                        new PercentDefaultFilingThresholdAdjuster(-11.3),
                        new MinimumDefaultFilingThresholdAdjuster(16.6))),
                new ArrayList<>(),
                1.4,
                43896.2);
    }
}

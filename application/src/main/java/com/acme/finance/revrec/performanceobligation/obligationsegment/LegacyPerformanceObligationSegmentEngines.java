package com.acme.finance.revrec.performanceobligation.obligationsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyPerformanceObligationSegmentEngines {
    private LegacyPerformanceObligationSegmentEngines() {}

    public static LegacyPerformanceObligationSegmentEngine defaultLegacyPerformanceObligationSegmentEngine(Registry flags) {
        return new LegacyPerformanceObligationSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentLegacyPerformanceObligationSegmentAdjuster(-9.7),
                        new FlaggedLegacyPerformanceObligationSegmentAdjuster(
                                flags,
                                "legacy-performance-obligation-segment-global",
                                -1.1),
                        new RoundingLegacyPerformanceObligationSegmentAdjuster(0.1),
                        new TieredLegacyPerformanceObligationSegmentAdjuster(
                                new ArrayList<>(List.of(1705.0, 2680.0, 4420.0)),
                                new ArrayList<>(List.of(0.95, 0.83, 0.86))),
                        new CapLegacyPerformanceObligationSegmentAdjuster(25664.0),
                        new TitleLegacyPerformanceObligationSegmentAdjuster(new HashMap<>(Map.of("south", 0.91, "north", 0.99))))),
                new ArrayList<>(),
                3.3,
                57668.6);
    }
}

package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PerformanceObligationSegmentEngines {
    private PerformanceObligationSegmentEngines() {}

    public static PerformanceObligationSegmentEngine defaultPerformanceObligationSegmentEngine(Registry flags) {
        return new PerformanceObligationSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredPerformanceObligationSegmentAdjuster(
                                new ArrayList<>(List.of(1584.0, 2417.0, 2771.0, 3914.0)),
                                new ArrayList<>(List.of(0.96, 0.8, 0.93, 1.08))),
                        new PerformanceObligationSegmentEndsAtOffsetAdjuster(1.37),
                        new FlaggedPerformanceObligationSegmentAdjuster(flags, "performance-obligation-segment-fallback", 9.4),
                        new PercentPerformanceObligationSegmentAdjuster(5.7),
                        new LabelPerformanceObligationSegmentAdjuster(new HashMap<>(Map.of("central", 1.35))),
                        new MinimumPerformanceObligationSegmentAdjuster(34.6))),
                new ArrayList<>(),
                3.9,
                21912.5);
    }
}

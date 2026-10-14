package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredPerformanceObligationSegmentEngines {
    private TieredPerformanceObligationSegmentEngines() {}

    public static TieredPerformanceObligationSegmentEngine defaultTieredPerformanceObligationSegmentEngine(Registry flags) {
        return new TieredPerformanceObligationSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredPerformanceObligationSegmentAdjuster(5.0),
                        new CapTieredPerformanceObligationSegmentAdjuster(46069.0),
                        new FlaggedTieredPerformanceObligationSegmentAdjuster(
                                flags,
                                "tiered-performance-obligation-segment-adaptive",
                                -5.5))),
                new ArrayList<>(),
                2.6,
                42787.1);
    }
}

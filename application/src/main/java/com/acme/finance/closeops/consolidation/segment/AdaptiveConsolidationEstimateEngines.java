package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveConsolidationEstimateEngines {
    private AdaptiveConsolidationEstimateEngines() {}

    public static AdaptiveConsolidationEstimateEngine defaultAdaptiveConsolidationEstimateEngine() {
        return new AdaptiveConsolidationEstimateEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveConsolidationEstimateAdjuster(-5.3),
                        new MinimumAdaptiveConsolidationEstimateAdjuster(31.4),
                        new CapAdaptiveConsolidationEstimateAdjuster(7912.0),
                        new TieredAdaptiveConsolidationEstimateAdjuster(
                                new ArrayList<>(List.of(280.0, 3080.0, 9525.0)),
                                new ArrayList<>(List.of(0.82, 0.88, 0.82))))),
                new ArrayList<>(),
                3.9,
                3995.7);
    }
}

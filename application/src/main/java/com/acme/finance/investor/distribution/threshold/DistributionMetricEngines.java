package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DistributionMetricEngines {
    private DistributionMetricEngines() {}

    public static DistributionMetricEngine defaultDistributionMetricEngine(Registry flags) {
        return new DistributionMetricEngine(
                new ArrayList<>(List.of(
                        new MinimumDistributionMetricAdjuster(47.4),
                        new FlaggedDistributionMetricAdjuster(flags, "distribution-metric-pending", -1.7),
                        new PercentDistributionMetricAdjuster(-22.8),
                        new TieredDistributionMetricAdjuster(
                                new ArrayList<>(List.of(1073.0, 2570.0, 3825.0)),
                                new ArrayList<>(List.of(0.88, 0.81, 1.02))))),
                new ArrayList<>(),
                3.3,
                90250.7);
    }
}

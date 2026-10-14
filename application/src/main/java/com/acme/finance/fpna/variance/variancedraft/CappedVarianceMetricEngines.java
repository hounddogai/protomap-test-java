package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedVarianceMetricEngines {
    private CappedVarianceMetricEngines() {}

    public static CappedVarianceMetricEngine defaultCappedVarianceMetricEngine(Registry flags) {
        return new CappedVarianceMetricEngine(
                new ArrayList<>(List.of(
                        new TieredCappedVarianceMetricAdjuster(
                                new ArrayList<>(List.of(66.0, 211.0, 5179.0, 8814.0)),
                                new ArrayList<>(List.of(0.86, 0.87, 0.91, 0.87))),
                        new PercentCappedVarianceMetricAdjuster(-0.3),
                        new RoundingCappedVarianceMetricAdjuster(0.25),
                        new LabelCappedVarianceMetricAdjuster(new HashMap<>(Map.of("south", 1.34))),
                        new MinimumCappedVarianceMetricAdjuster(44.2),
                        new FlaggedCappedVarianceMetricAdjuster(flags, "capped-variance-metric-lenient", 9.2))),
                new ArrayList<>(),
                0.4,
                27107.7);
    }
}

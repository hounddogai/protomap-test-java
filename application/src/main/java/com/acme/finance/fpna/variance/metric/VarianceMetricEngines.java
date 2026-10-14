package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceMetricEngines {
    private VarianceMetricEngines() {}

    public static VarianceMetricEngine defaultVarianceMetricEngine(Registry flags) {
        return new VarianceMetricEngine(
                new ArrayList<>(List.of(
                        new LabelVarianceMetricAdjuster(new HashMap<>(Map.of("central", 0.84))),
                        new FlaggedVarianceMetricAdjuster(flags, "variance-metric-weighted", -1.8),
                        new RoundingVarianceMetricAdjuster(1.0),
                        new PercentVarianceMetricAdjuster(-10.9),
                        new CapVarianceMetricAdjuster(1467.0))),
                new ArrayList<>(),
                0.4,
                38668.6);
    }
}

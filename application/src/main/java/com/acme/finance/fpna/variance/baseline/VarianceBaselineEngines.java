package com.acme.finance.fpna.variance.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceBaselineEngines {
    private VarianceBaselineEngines() {}

    public static VarianceBaselineEngine defaultVarianceBaselineEngine() {
        return new VarianceBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumVarianceBaselineAdjuster(0.9),
                        new PercentVarianceBaselineAdjuster(-8.3),
                        new VarianceBaselineValueDateOffsetAdjuster(0.68),
                        new LabelVarianceBaselineAdjuster(new HashMap<>(Map.of("north", 0.87, "south", 1.32, "retail", 1.25))))),
                new ArrayList<>(),
                3.7,
                94210.7);
    }
}

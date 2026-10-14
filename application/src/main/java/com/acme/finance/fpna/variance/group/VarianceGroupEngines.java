package com.acme.finance.fpna.variance.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VarianceGroupEngines {
    private VarianceGroupEngines() {}

    public static VarianceGroupEngine defaultVarianceGroupEngine() {
        return new VarianceGroupEngine(
                new ArrayList<>(List.of(
                        new TitleVarianceGroupAdjuster(new HashMap<>(Map.of("south", 1.29, "central", 1.01, "online", 1.24))),
                        new RoundingVarianceGroupAdjuster(5.0),
                        new MinimumVarianceGroupAdjuster(5.0),
                        new VarianceGroupDiscountOffsetAdjuster(1.68),
                        new TieredVarianceGroupAdjuster(
                                new ArrayList<>(List.of(1332.0, 3089.0, 5559.0)),
                                new ArrayList<>(List.of(1.09, 1.04, 0.92))))),
                new ArrayList<>(),
                4.8,
                36366.5);
    }
}

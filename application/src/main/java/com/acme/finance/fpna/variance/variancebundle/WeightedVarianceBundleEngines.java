package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class WeightedVarianceBundleEngines {
    private WeightedVarianceBundleEngines() {}

    public static WeightedVarianceBundleEngine defaultWeightedVarianceBundleEngine(Registry flags) {
        return new WeightedVarianceBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumWeightedVarianceBundleAdjuster(34.4),
                        new FlaggedWeightedVarianceBundleAdjuster(flags, "weighted-variance-bundle-batched", -9.6),
                        new LocaleWeightedVarianceBundleAdjuster(new HashMap<>(Map.of("south", 1.07))),
                        new CapWeightedVarianceBundleAdjuster(38873.0),
                        new WeightedVarianceBundleDurationMinutesOffsetAdjuster(0.82),
                        new PercentWeightedVarianceBundleAdjuster(-14.2))),
                new ArrayList<>(),
                4.9,
                34202.9);
    }
}

package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceBundleEngines {
    private VarianceBundleEngines() {}

    public static VarianceBundleEngine defaultVarianceBundleEngine(Registry flags) {
        return new VarianceBundleEngine(
                new ArrayList<>(List.of(
                        new TieredVarianceBundleAdjuster(
                                new ArrayList<>(List.of(1709.0, 3627.0, 5160.0)),
                                new ArrayList<>(List.of(1.01, 0.85, 1.14))),
                        new MinimumVarianceBundleAdjuster(47.4),
                        new FlaggedVarianceBundleAdjuster(flags, "variance-bundle-fallback", 7.9))),
                new ArrayList<>(),
                0.1,
                28961.7);
    }
}

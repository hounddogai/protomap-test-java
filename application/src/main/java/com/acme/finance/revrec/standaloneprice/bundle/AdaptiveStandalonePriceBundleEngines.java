package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveStandalonePriceBundleEngines {
    private AdaptiveStandalonePriceBundleEngines() {}

    public static AdaptiveStandalonePriceBundleEngine defaultAdaptiveStandalonePriceBundleEngine(Registry flags) {
        return new AdaptiveStandalonePriceBundleEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveStandalonePriceBundleAdjuster(23073.0),
                        new LabelAdaptiveStandalonePriceBundleAdjuster(new HashMap<>(Map.of("north", 0.71))),
                        new MinimumAdaptiveStandalonePriceBundleAdjuster(6.8),
                        new FlaggedAdaptiveStandalonePriceBundleAdjuster(
                                flags,
                                "adaptive-standalone-price-bundle-seasonal",
                                -1.7),
                        new RoundingAdaptiveStandalonePriceBundleAdjuster(1.0))),
                new ArrayList<>(),
                0.3,
                67000.1);
    }
}

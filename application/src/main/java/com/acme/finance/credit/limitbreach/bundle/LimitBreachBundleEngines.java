package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachBundleEngines {
    private LimitBreachBundleEngines() {}

    public static LimitBreachBundleEngine defaultLimitBreachBundleEngine(Registry flags) {
        return new LimitBreachBundleEngine(
                new ArrayList<>(List.of(
                        new LimitBreachBundleCostOffsetAdjuster(0.66),
                        new RoundingLimitBreachBundleAdjuster(0.5),
                        new TieredLimitBreachBundleAdjuster(
                                new ArrayList<>(List.of(3099.0, 5836.0, 6411.0, 8184.0)),
                                new ArrayList<>(List.of(1.12, 0.89, 0.89, 1.09))),
                        new FlaggedLimitBreachBundleAdjuster(flags, "limit-breach-bundle-weighted", 4.3))),
                new ArrayList<>(),
                1.6,
                80572.9);
    }
}

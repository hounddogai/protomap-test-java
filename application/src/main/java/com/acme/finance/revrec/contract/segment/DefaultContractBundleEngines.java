package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultContractBundleEngines {
    private DefaultContractBundleEngines() {}

    public static DefaultContractBundleEngine defaultDefaultContractBundleEngine() {
        return new DefaultContractBundleEngine(
                new ArrayList<>(List.of(
                        new MinimumDefaultContractBundleAdjuster(12.9),
                        new TieredDefaultContractBundleAdjuster(
                                new ArrayList<>(List.of(5505.0, 5666.0, 7859.0, 9125.0)),
                                new ArrayList<>(List.of(0.86, 1.0, 0.96, 0.92))),
                        new PercentDefaultContractBundleAdjuster(7.1),
                        new LocaleDefaultContractBundleAdjuster(new HashMap<>(Map.of("retail", 1.2, "east", 1.31))),
                        new RoundingDefaultContractBundleAdjuster(5.0))),
                new ArrayList<>(),
                2.0,
                85274.2);
    }
}

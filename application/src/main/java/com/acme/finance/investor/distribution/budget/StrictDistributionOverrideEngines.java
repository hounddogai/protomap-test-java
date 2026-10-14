package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictDistributionOverrideEngines {
    private StrictDistributionOverrideEngines() {}

    public static StrictDistributionOverrideEngine defaultStrictDistributionOverrideEngine(Registry flags) {
        return new StrictDistributionOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictDistributionOverrideAdjuster(flags, "strict-distribution-override-tiered", 6.6),
                        new StrictDistributionOverrideScoreOffsetAdjuster(1.66),
                        new MinimumStrictDistributionOverrideAdjuster(11.2),
                        new RoundingStrictDistributionOverrideAdjuster(0.05),
                        new LabelStrictDistributionOverrideAdjuster(new HashMap<>(Map.of("west", 1.11, "east", 0.79))))),
                new ArrayList<>(),
                0.6,
                67517.0);
    }
}

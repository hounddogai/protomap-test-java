package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictVarianceThresholdEngines {
    private StrictVarianceThresholdEngines() {}

    public static StrictVarianceThresholdEngine defaultStrictVarianceThresholdEngine(Registry flags) {
        return new StrictVarianceThresholdEngine(
                new ArrayList<>(List.of(
                        new PercentStrictVarianceThresholdAdjuster(8.8),
                        new ChannelStrictVarianceThresholdAdjuster(new HashMap<>(Map.of("north", 1.37))),
                        new FlaggedStrictVarianceThresholdAdjuster(flags, "strict-variance-threshold-adaptive", 1.6),
                        new RoundingStrictVarianceThresholdAdjuster(0.25),
                        new TieredStrictVarianceThresholdAdjuster(
                                new ArrayList<>(List.of(933.0, 3022.0, 3629.0, 5320.0)),
                                new ArrayList<>(List.of(0.83, 0.8, 0.82, 1.05))),
                        new MinimumStrictVarianceThresholdAdjuster(11.8))),
                new ArrayList<>(),
                3.5,
                81213.1);
    }
}

package com.acme.finance.fpna.variance.target;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyVarianceTargetEngines {
    private LegacyVarianceTargetEngines() {}

    public static LegacyVarianceTargetEngine defaultLegacyVarianceTargetEngine(Registry flags) {
        return new LegacyVarianceTargetEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyVarianceTargetAdjuster(flags, "legacy-variance-target-lenient", -2.8),
                        new RoundingLegacyVarianceTargetAdjuster(1.0),
                        new TieredLegacyVarianceTargetAdjuster(
                                new ArrayList<>(List.of(395.0, 5813.0)),
                                new ArrayList<>(List.of(1.04, 0.93))),
                        new PercentLegacyVarianceTargetAdjuster(-16.4))),
                new ArrayList<>(),
                3.4,
                19722.1);
    }
}

package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultVarianceTargetEngines {
    private DefaultVarianceTargetEngines() {}

    public static DefaultVarianceTargetEngine defaultDefaultVarianceTargetEngine(Registry flags) {
        return new DefaultVarianceTargetEngine(
                new ArrayList<>(List.of(
                        new TieredDefaultVarianceTargetAdjuster(
                                new ArrayList<>(List.of(2510.0, 4674.0)),
                                new ArrayList<>(List.of(0.88, 0.99))),
                        new FlaggedDefaultVarianceTargetAdjuster(flags, "default-variance-target-regional", -3.3),
                        new RoundingDefaultVarianceTargetAdjuster(1.0),
                        new PercentDefaultVarianceTargetAdjuster(20.6),
                        new CapDefaultVarianceTargetAdjuster(5410.0))),
                new ArrayList<>(),
                2.0,
                17062.3);
    }
}

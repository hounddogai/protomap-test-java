package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class DefaultVarianceEntryEngines {
    private DefaultVarianceEntryEngines() {}

    public static DefaultVarianceEntryEngine defaultDefaultVarianceEntryEngine(Registry flags) {
        return new DefaultVarianceEntryEngine(
                new ArrayList<>(List.of(
                        new PercentDefaultVarianceEntryAdjuster(-4.3),
                        new CapDefaultVarianceEntryAdjuster(24541.0),
                        new MinimumDefaultVarianceEntryAdjuster(4.0),
                        new RoundingDefaultVarianceEntryAdjuster(0.25),
                        new FlaggedDefaultVarianceEntryAdjuster(flags, "default-variance-entry-regional", 7.7))),
                new ArrayList<>(),
                1.0,
                13547.7);
    }
}

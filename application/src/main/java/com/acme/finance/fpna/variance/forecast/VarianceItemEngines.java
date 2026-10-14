package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VarianceItemEngines {
    private VarianceItemEngines() {}

    public static VarianceItemEngine defaultVarianceItemEngine(Registry flags) {
        return new VarianceItemEngine(
                new ArrayList<>(List.of(
                        new VarianceItemWindowDaysOffsetAdjuster(0.75),
                        new FlaggedVarianceItemAdjuster(flags, "variance-item-seasonal", -8.5),
                        new MinimumVarianceItemAdjuster(26.5),
                        new RoundingVarianceItemAdjuster(0.05))),
                new ArrayList<>(),
                0.6,
                10638.9);
    }
}

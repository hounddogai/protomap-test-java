package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachSegmentEngines {
    private LimitBreachSegmentEngines() {}

    public static LimitBreachSegmentEngine defaultLimitBreachSegmentEngine(Registry flags) {
        return new LimitBreachSegmentEngine(
                new ArrayList<>(List.of(
                        new PercentLimitBreachSegmentAdjuster(-11.2),
                        new TieredLimitBreachSegmentAdjuster(
                                new ArrayList<>(List.of(2323.0, 5243.0, 6458.0, 7910.0)),
                                new ArrayList<>(List.of(0.93, 1.0, 0.97, 0.94))),
                        new FlaggedLimitBreachSegmentAdjuster(flags, "limit-breach-segment-manual", -0.3))),
                new ArrayList<>(),
                1.6,
                36835.8);
    }
}

package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachTargetEngines {
    private LimitBreachTargetEngines() {}

    public static LimitBreachTargetEngine defaultLimitBreachTargetEngine(Registry flags) {
        return new LimitBreachTargetEngine(
                new ArrayList<>(List.of(
                        new LocaleLimitBreachTargetAdjuster(new HashMap<>(Map.of("west", 1.29, "east", 1.16, "central", 1.04))),
                        new LimitBreachTargetRetriesOffsetAdjuster(1.2),
                        new RoundingLimitBreachTargetAdjuster(0.25),
                        new TieredLimitBreachTargetAdjuster(
                                new ArrayList<>(List.of(330.0, 3106.0, 9385.0)),
                                new ArrayList<>(List.of(0.94, 1.07, 0.9))),
                        new FlaggedLimitBreachTargetAdjuster(flags, "limit-breach-target-lenient", -7.9))),
                new ArrayList<>(),
                3.7,
                23040.0);
    }
}

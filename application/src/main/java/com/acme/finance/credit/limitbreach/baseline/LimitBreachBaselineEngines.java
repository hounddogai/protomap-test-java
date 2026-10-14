package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachBaselineEngines {
    private LimitBreachBaselineEngines() {}

    public static LimitBreachBaselineEngine defaultLimitBreachBaselineEngine(Registry flags) {
        return new LimitBreachBaselineEngine(
                new ArrayList<>(List.of(
                        new LimitBreachBaselineUpdatedAtOffsetAdjuster(1.86),
                        new FlaggedLimitBreachBaselineAdjuster(flags, "limit-breach-baseline-pending", 6.6),
                        new NameLimitBreachBaselineAdjuster(new HashMap<>(Map.of("retail", 0.9, "east", 1.36, "west", 1.11))))),
                new ArrayList<>(),
                1.3,
                58112.4);
    }
}

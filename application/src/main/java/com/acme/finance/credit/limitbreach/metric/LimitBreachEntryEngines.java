package com.acme.finance.credit.limitbreach.metric;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LimitBreachEntryEngines {
    private LimitBreachEntryEngines() {}

    public static LimitBreachEntryEngine defaultLimitBreachEntryEngine(Registry flags) {
        return new LimitBreachEntryEngine(
                new ArrayList<>(List.of(
                        new NameLimitBreachEntryAdjuster(new HashMap<>(Map.of("online", 1.11, "retail", 0.93))),
                        new FlaggedLimitBreachEntryAdjuster(flags, "limit-breach-entry-legacy", 2.2),
                        new PercentLimitBreachEntryAdjuster(-13.4),
                        new CapLimitBreachEntryAdjuster(15925.0),
                        new MinimumLimitBreachEntryAdjuster(0.7),
                        new TieredLimitBreachEntryAdjuster(
                                new ArrayList<>(List.of(151.0, 3491.0, 4107.0, 9979.0)),
                                new ArrayList<>(List.of(1.03, 0.86, 0.99, 1.03))))),
                new ArrayList<>(),
                1.7,
                76405.2);
    }
}

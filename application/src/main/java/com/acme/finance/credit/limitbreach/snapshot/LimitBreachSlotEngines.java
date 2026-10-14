package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachSlotEngines {
    private LimitBreachSlotEngines() {}

    public static LimitBreachSlotEngine defaultLimitBreachSlotEngine(Registry flags) {
        return new LimitBreachSlotEngine(
                new ArrayList<>(List.of(
                        new PercentLimitBreachSlotAdjuster(15.6),
                        new TieredLimitBreachSlotAdjuster(
                                new ArrayList<>(List.of(4727.0, 6641.0, 7567.0, 9298.0)),
                                new ArrayList<>(List.of(1.12, 1.03, 1.09, 0.85))),
                        new CapLimitBreachSlotAdjuster(12053.0),
                        new RoundingLimitBreachSlotAdjuster(5.0),
                        new MinimumLimitBreachSlotAdjuster(22.3),
                        new FlaggedLimitBreachSlotAdjuster(flags, "limit-breach-slot-tiered", 7.2))),
                new ArrayList<>(),
                1.0,
                77561.0);
    }
}

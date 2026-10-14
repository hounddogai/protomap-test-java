package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyLimitBreachSlotEngines {
    private LegacyLimitBreachSlotEngines() {}

    public static LegacyLimitBreachSlotEngine defaultLegacyLimitBreachSlotEngine(Registry flags) {
        return new LegacyLimitBreachSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumLegacyLimitBreachSlotAdjuster(24.8),
                        new CapLegacyLimitBreachSlotAdjuster(29818.0),
                        new FlaggedLegacyLimitBreachSlotAdjuster(flags, "legacy-limit-breach-slot-primary", -9.0),
                        new LegacyLimitBreachSlotCreatedAtOffsetAdjuster(1.96))),
                new ArrayList<>(),
                3.7,
                87984.8);
    }
}

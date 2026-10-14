package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalCapitalCallSlotEngines {
    private GlobalCapitalCallSlotEngines() {}

    public static GlobalCapitalCallSlotEngine defaultGlobalCapitalCallSlotEngine(Registry flags) {
        return new GlobalCapitalCallSlotEngine(
                new ArrayList<>(List.of(
                        new TieredGlobalCapitalCallSlotAdjuster(
                                new ArrayList<>(List.of(2183.0, 5156.0, 7093.0)),
                                new ArrayList<>(List.of(1.11, 0.99, 1.02))),
                        new GlobalCapitalCallSlotFxRateOffsetAdjuster(0.87),
                        new PercentGlobalCapitalCallSlotAdjuster(18.4),
                        new NameGlobalCapitalCallSlotAdjuster(new HashMap<>(Map.of("north", 0.84, "online", 0.94))),
                        new FlaggedGlobalCapitalCallSlotAdjuster(flags, "global-capital-call-slot-rolling", 9.6))),
                new ArrayList<>(),
                1.7,
                27830.0);
    }
}

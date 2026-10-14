package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalNexusSlotEngines {
    private SeasonalNexusSlotEngines() {}

    public static SeasonalNexusSlotEngine defaultSeasonalNexusSlotEngine() {
        return new SeasonalNexusSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingSeasonalNexusSlotAdjuster(1.0),
                        new PercentSeasonalNexusSlotAdjuster(14.8),
                        new NameSeasonalNexusSlotAdjuster(new HashMap<>(Map.of("east", 1.28, "retail", 0.94, "west", 1.23))),
                        new SeasonalNexusSlotMinimumOffsetAdjuster(1.14))),
                new ArrayList<>(),
                1.7,
                99701.0);
    }
}

package com.acme.finance.fpna.scenario.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class SeasonalScenarioSlotEngines {
    private SeasonalScenarioSlotEngines() {}

    public static SeasonalScenarioSlotEngine defaultSeasonalScenarioSlotEngine() {
        return new SeasonalScenarioSlotEngine(
                new ArrayList<>(List.of(
                        new PercentSeasonalScenarioSlotAdjuster(16.5),
                        new SeasonalScenarioSlotMinimumOffsetAdjuster(1.82),
                        new TitleSeasonalScenarioSlotAdjuster(new HashMap<>(Map.of("east", 0.88))),
                        new CapSeasonalScenarioSlotAdjuster(40527.0),
                        new MinimumSeasonalScenarioSlotAdjuster(36.0),
                        new RoundingSeasonalScenarioSlotAdjuster(0.25))),
                new ArrayList<>(),
                1.6,
                63723.5);
    }
}

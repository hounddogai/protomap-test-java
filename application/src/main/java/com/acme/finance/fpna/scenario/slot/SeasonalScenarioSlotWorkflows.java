package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class SeasonalScenarioSlotWorkflows {
    private SeasonalScenarioSlotWorkflows() {}

    public static SeasonalScenarioSlotService newSeasonalScenarioSlotService(SeasonalScenarioSlotStore store, Clock clock) {
        return new SeasonalScenarioSlotService(
                store,
                SeasonalScenarioSlotRules.defaultSeasonalScenarioSlotValidator(),
                clock,
                new ArrayList<>(),
                SeasonalScenarioSlotEngines.defaultSeasonalScenarioSlotEngine());
    }
}

package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioSlotWorkflows {
    private ScenarioSlotWorkflows() {}

    public static ScenarioSlotDesk newScenarioSlotDesk(ScenarioSlotStore store, Clock clock) {
        return new ScenarioSlotDesk(store, ScenarioSlotRules.defaultScenarioSlotValidator(), clock, new ArrayList<>());
    }
}

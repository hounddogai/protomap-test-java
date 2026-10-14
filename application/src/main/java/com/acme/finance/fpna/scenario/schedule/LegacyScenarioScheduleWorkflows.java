package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LegacyScenarioScheduleWorkflows {
    private LegacyScenarioScheduleWorkflows() {}

    public static LegacyScenarioScheduleDesk newLegacyScenarioScheduleDesk(LegacyScenarioScheduleStore store, Clock clock) {
        return new LegacyScenarioScheduleDesk(
                store,
                LegacyScenarioScheduleRules.defaultLegacyScenarioScheduleValidator(),
                clock,
                new ArrayList<>(),
                LegacyScenarioScheduleEngines.defaultLegacyScenarioScheduleEngine());
    }
}

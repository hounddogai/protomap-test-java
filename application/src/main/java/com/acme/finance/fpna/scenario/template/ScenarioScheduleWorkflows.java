package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ScenarioScheduleWorkflows {
    private ScenarioScheduleWorkflows() {}

    public static ScenarioScheduleCoordinator newScenarioScheduleCoordinator(ScenarioScheduleStore store, Clock clock, Registry flags) {
        return new ScenarioScheduleCoordinator(
                store,
                ScenarioScheduleRules.defaultScenarioScheduleValidator(),
                clock,
                new ArrayList<>(),
                ScenarioScheduleEngines.defaultScenarioScheduleEngine(flags));
    }
}

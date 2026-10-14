package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class DefaultScenarioScheduleWorkflows {
    private DefaultScenarioScheduleWorkflows() {}

    public static DefaultScenarioScheduleWorkflow newDefaultScenarioScheduleWorkflow(DefaultScenarioScheduleStore store, Clock clock) {
        return new DefaultScenarioScheduleWorkflow(
                store,
                DefaultScenarioScheduleRules.defaultDefaultScenarioScheduleValidator(),
                clock,
                new ArrayList<>());
    }
}

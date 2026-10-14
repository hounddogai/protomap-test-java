package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ScenarioMetricWorkflows {
    private ScenarioMetricWorkflows() {}

    public static ScenarioMetricDesk newScenarioMetricDesk(ScenarioMetricStore store, Clock clock) {
        return new ScenarioMetricDesk(
                store,
                ScenarioMetricRules.defaultScenarioMetricValidator(),
                clock,
                new ArrayList<>());
    }
}
